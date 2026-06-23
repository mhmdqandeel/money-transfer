package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.domain;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenCreator;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.TokenGenerator;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.dto.TokenPayload;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.UUID;
import com.progressoft.aiva.induction.money.transfer.core.user.embeded.entity.UserType;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GenerateTokenUseCaseTest {

    private static final long EXPIRATION_MINUTES = 15L;
    private static final int NUMBER_OF_TOKENS_TO_KEEP = 5;

    @Mock
    private UserTokenDao userTokenDao;

    @Mock(answer = Answers.RETURNS_SELF)
    private UserTokenCreator userTokenCreator;

    private final TransactionExecuter transactionExecuter = new TransactionExecuter() {
        @Override
        public <T> T execute(java.util.function.Supplier<T> supplier) {
            return supplier.get();
        }

        @Override
        public void executeWithoutResult(Runnable runnable) {
            runnable.run();
        }
    };

    @Mock
    private UserIdentity userIdentity;

    @Mock
    private UserTokenIdentity createdUserTokenIdentity;

    @Mock
    private UserTokenIdentity savedUserTokenIdentity;

    @Mock
    private TokenGenerator tokenGenerator;

    private GenerateTokenUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new GenerateTokenUseCase(userTokenDao, EXPIRATION_MINUTES, NUMBER_OF_TOKENS_TO_KEEP, transactionExecuter, tokenGenerator);
        when(userIdentity.getUsername()).thenReturn("username");
        when(userIdentity.getType()).thenReturn(UserType.CUSTOMER);
    }

    @Test
    void givenValidUser_whenExecute_thenReturnSavedUserToken() {
        // Given
        when(userIdentity.getUuid()).thenReturn("user-uuid");
        when(userIdentity.getUsername()).thenReturn("username");
        when(userIdentity.getType()).thenReturn(UserType.CUSTOMER);
        when(userTokenDao.creator()).thenReturn(userTokenCreator);
        when(userTokenCreator.user(userIdentity)).thenReturn(userTokenCreator);

        when(userTokenCreator.lastUsedAt(any(LocalDateTime.class))).thenReturn(userTokenCreator);
        when(userTokenCreator.create()).thenReturn(createdUserTokenIdentity);
        when(userTokenDao.save(createdUserTokenIdentity)).thenReturn(savedUserTokenIdentity);
        when(tokenGenerator.generate(any(TokenPayload.class))).thenReturn("generated-token");

        // When
        String actual = useCase.execute(userIdentity);

        // Then
        assertEquals("generated-token", actual);
        verify(userTokenDao).updateActiveTokenWithLimit("user-uuid", NUMBER_OF_TOKENS_TO_KEEP - 1);
        verify(userTokenDao).creator();
        verify(userTokenCreator).user(userIdentity);
        verify(userTokenCreator).create();
        verify(userTokenDao).save(createdUserTokenIdentity);
    }

    @Test
    void givenConfiguredExpirationMinutes_whenExecute_thenSetExpirationToConfiguredTimeWindow() {
        // Given
        ArgumentCaptor<TokenPayload> payloadCaptor = ArgumentCaptor.forClass(TokenPayload.class);
        when(userIdentity.getUuid()).thenReturn("user-uuid");
        when(userIdentity.getUsername()).thenReturn("username");
        when(userIdentity.getType()).thenReturn(UserType.CUSTOMER);
        when(userTokenDao.creator()).thenReturn(userTokenCreator);
        when(userTokenCreator.user(userIdentity)).thenReturn(userTokenCreator);

        when(userTokenCreator.lastUsedAt(any(LocalDateTime.class))).thenReturn(userTokenCreator);
        when(userTokenCreator.create()).thenReturn(createdUserTokenIdentity);
        when(userTokenDao.save(createdUserTokenIdentity)).thenReturn(savedUserTokenIdentity);
        when(tokenGenerator.generate(any(TokenPayload.class))).thenReturn("generated-token");

        LocalDateTime beforeExecution = LocalDateTime.now().plusMinutes(EXPIRATION_MINUTES);

        // When
        useCase.execute(userIdentity);

        // Then
        LocalDateTime afterExecution = LocalDateTime.now().plusMinutes(EXPIRATION_MINUTES);
        verify(tokenGenerator).generate(payloadCaptor.capture());
        TokenPayload actualPayload = payloadCaptor.getValue();
        LocalDateTime actualExpiresAt = actualPayload.expiryDate();
        assertFalse(actualExpiresAt.isBefore(beforeExecution));
        assertFalse(actualExpiresAt.isAfter(afterExecution));
    }

    @Test
    void givenValidUser_whenExecute_thenUpdateActiveTokenWithLimit() {
        // Given
        when(userIdentity.getUuid()).thenReturn("user-uuid");
        when(userIdentity.getUsername()).thenReturn("username");
        when(userIdentity.getType()).thenReturn(UserType.CUSTOMER);
        when(userTokenDao.creator()).thenReturn(userTokenCreator);
        when(userTokenCreator.user(userIdentity)).thenReturn(userTokenCreator);

        when(userTokenCreator.lastUsedAt(any(LocalDateTime.class))).thenReturn(userTokenCreator);
        when(userTokenCreator.create()).thenReturn(createdUserTokenIdentity);
        when(userTokenDao.save(createdUserTokenIdentity)).thenReturn(savedUserTokenIdentity);

        when(tokenGenerator.generate(any(TokenPayload.class))).thenReturn("generated-token");

        // When
        useCase.execute(userIdentity);

        // Then
        verify(userTokenDao).updateActiveTokenWithLimit("user-uuid", NUMBER_OF_TOKENS_TO_KEEP - 1);
    }

    @Test
    void givenValidUser_whenExecute_thenGenerateUuidToken() {
        // Given
        ArgumentCaptor<TokenPayload> payloadCaptor = ArgumentCaptor.forClass(TokenPayload.class);
        when(userIdentity.getUuid()).thenReturn("user-uuid");
        when(userIdentity.getUsername()).thenReturn("username");
        when(userIdentity.getType()).thenReturn(UserType.CUSTOMER);
        when(userTokenDao.creator()).thenReturn(userTokenCreator);
        when(userTokenCreator.user(userIdentity)).thenReturn(userTokenCreator);

        when(userTokenCreator.lastUsedAt(any(LocalDateTime.class))).thenReturn(userTokenCreator);
        when(userTokenCreator.create()).thenReturn(createdUserTokenIdentity);
        when(userTokenDao.save(createdUserTokenIdentity)).thenReturn(savedUserTokenIdentity);

        String generated = UUID.randomUUID().toString();
        when(tokenGenerator.generate(any(TokenPayload.class))).thenReturn(generated);

        // When
        String actual = useCase.execute(userIdentity);

        // Then
        verify(tokenGenerator).generate(payloadCaptor.capture());
        assertEquals(generated, actual);
        assertDoesNotThrow(() -> UUID.fromString(actual));
    }

    @Test
    void givenValidUser_whenExecute_thenSetLastUsedAt() {
        // Given
        ArgumentCaptor<LocalDateTime> lastUsedAtCaptor = ArgumentCaptor.forClass(LocalDateTime.class);
        when(userIdentity.getUuid()).thenReturn("user-uuid");
        when(userIdentity.getUsername()).thenReturn("username");
        when(userIdentity.getType()).thenReturn(UserType.CUSTOMER);
        when(userTokenDao.creator()).thenReturn(userTokenCreator);
        when(userTokenCreator.user(userIdentity)).thenReturn(userTokenCreator);

        when(userTokenCreator.lastUsedAt(any(LocalDateTime.class))).thenReturn(userTokenCreator);
        when(userTokenCreator.create()).thenReturn(createdUserTokenIdentity);
        when(userTokenDao.save(createdUserTokenIdentity)).thenReturn(savedUserTokenIdentity);
        when(tokenGenerator.generate(any(TokenPayload.class))).thenReturn("generated-token");

        // When
        useCase.execute(userIdentity);

        // Then
        verify(userTokenCreator).lastUsedAt(lastUsedAtCaptor.capture());
        LocalDateTime actualLastUsedAt = lastUsedAtCaptor.getValue();
        assertFalse(actualLastUsedAt.isAfter(LocalDateTime.now()));
    }
}