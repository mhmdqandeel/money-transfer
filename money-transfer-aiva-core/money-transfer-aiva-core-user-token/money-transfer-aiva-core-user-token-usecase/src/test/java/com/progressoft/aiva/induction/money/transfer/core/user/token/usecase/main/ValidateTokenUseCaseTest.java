package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.main;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.UnauthorizedException;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenUpdater;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.function.TokenVerifier;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.errors.UserTokenErrors;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ValidateTokenUseCaseTest {

    @Mock
    private UserTokenDao userTokenDao;

    @Mock
    private TokenVerifier tokenVerifier;

    @Mock
    private UserTokenIdentity userToken;

    @Mock
    private UserTokenUpdater userTokenUpdater;

    @InjectMocks
    private ValidateTokenUseCase validateTokenUseCase;

    @Test
    void givenValidToken_whenExecute_thenUpdateLastUsedAt() {
        // Given
        String token = "valid-token";
        String accessTokenId = "access-token-id";

        when(tokenVerifier.verify(token)).thenReturn(accessTokenId);

        when(userTokenDao.findByUuidAndStatus(accessTokenId, TokenStatus.ACTIVE))
                .thenReturn(Optional.of(userToken));

        when(userToken.getLastUsedAt())
                .thenReturn(LocalDateTime.now().minusMinutes(5));

        when(userTokenDao.updater(userToken))
                .thenReturn(userTokenUpdater);

        when(userTokenUpdater.lastUsedAt(any()))
                .thenReturn(userTokenUpdater);

        when(userTokenUpdater.update())
                .thenReturn(userToken);

        // When
        validateTokenUseCase.execute(token);

        // Then
        verify(userTokenDao).save(userToken);
    }

    @Test
    void givenMissingToken_whenExecute_thenThrowUnauthorizedExceptionWithUserTokenNotFound() {
        // Given
        String token = "missing-token";
        String tokenId = "missing-token-id";

        when(tokenVerifier.verify(token)).thenReturn(tokenId);
        when(userTokenDao.findByUuidAndStatus(tokenId, TokenStatus.ACTIVE)).thenReturn(Optional.empty());

        // When
        UnauthorizedException actual = assertThrows(UnauthorizedException.class, () -> validateTokenUseCase.execute(token));

        // Then
        assertEquals(UserTokenErrors.USER_TOKEN_NOT_FOUND, actual.getError());
        verify(tokenVerifier).verify(token);
        verify(userTokenDao).findByUuidAndStatus(tokenId, TokenStatus.ACTIVE);
        verifyNoInteractions(userTokenUpdater);
    }

    @Test
    void givenNullToken_whenExecute_thenThrowUnauthorizedExceptionWithUserTokenNotFound() {
        // Given
        when(tokenVerifier.verify(null)).thenReturn(null);
        when(userTokenDao.findByUuidAndStatus(null, TokenStatus.ACTIVE)).thenReturn(Optional.empty());

        // When
        UnauthorizedException actual = assertThrows(UnauthorizedException.class, () -> validateTokenUseCase.execute(null));

        // Then
        assertEquals(UserTokenErrors.USER_TOKEN_NOT_FOUND, actual.getError());
        verify(tokenVerifier).verify(null);
        verify(userTokenDao).findByUuidAndStatus(null, TokenStatus.ACTIVE);
        verifyNoInteractions(userTokenUpdater);
    }

}