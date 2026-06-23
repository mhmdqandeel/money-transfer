package com.progressoft.aiva.induction.money.transfer.core.user.usecase.mian;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.UnauthorizedException;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.user.dao.UserDao;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.request.LoginRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.factory.response.LoginResponse;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.domain.UserTokenUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.usecase.errors.UserErrors;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoginUseCaseTest {

    @Mock
    private UserDao userDao;

    @Mock
    private UserTokenUseCaseDomainFactory useCaseDomainFactory;

    @Mock
    private FunctionalUseCase<UserIdentity, String> generateTokenUseCase;

    @Mock
    private UserIdentity user;

    @InjectMocks
    private LoginUseCase loginUseCase;

    @Test
    void givenValidCredentials_whenExecute_thenReturnLoginResponseWithToken() {
        // Given
        String username = "john.doe";
        String password = "secret123";
        String token = "generated-token";
        LoginRequest request = new LoginRequest(username, password);

        when(userDao.findByUsername(username)).thenReturn(Optional.of(user));
        when(user.getPassword()).thenReturn(password);
        when(useCaseDomainFactory.generateTokenUseCase()).thenReturn(generateTokenUseCase);
        when(generateTokenUseCase.execute(user)).thenReturn(token);

        // When
        LoginResponse actual = loginUseCase.execute(request);

        // Then
        assertEquals(token, actual.token());
        verify(userDao).findByUsername(username);
        verify(user).getPassword();
        verify(useCaseDomainFactory).generateTokenUseCase();
        verify(generateTokenUseCase).execute(user);
    }

    @Test
    void givenUnknownUsername_whenExecute_thenThrowUnauthorizedExceptionWithUserNotFound() {
        // Given
        String username = "unknown-user";
        LoginRequest request = new LoginRequest(username, "any-password");

        when(userDao.findByUsername(username)).thenReturn(Optional.empty());

        // When
        UnauthorizedException actual = assertThrows(UnauthorizedException.class, () -> loginUseCase.execute(request));

        // Then
        assertEquals(UserErrors.USER_NOT_FOUND, actual.getError());
        verify(userDao).findByUsername(username);
        verifyNoInteractions(useCaseDomainFactory, generateTokenUseCase);
    }

    @Test
    void givenWrongPassword_whenExecute_thenThrowUnauthorizedExceptionWithPasswordNotMatch() {
        // Given
        String username = "john.doe";
        String storedPassword = "stored-password";
        LoginRequest request = new LoginRequest(username, "wrong-password");

        when(userDao.findByUsername(username)).thenReturn(Optional.of(user));
        when(user.getPassword()).thenReturn(storedPassword);

        // When
        UnauthorizedException actual = assertThrows(UnauthorizedException.class, () -> loginUseCase.execute(request));

        // Then
        assertEquals(UserErrors.PASSWORD_NOT_MATCH, actual.getError());
        verify(userDao).findByUsername(username);
        verify(user).getPassword();
        verifyNoInteractions(useCaseDomainFactory, generateTokenUseCase);
    }
}