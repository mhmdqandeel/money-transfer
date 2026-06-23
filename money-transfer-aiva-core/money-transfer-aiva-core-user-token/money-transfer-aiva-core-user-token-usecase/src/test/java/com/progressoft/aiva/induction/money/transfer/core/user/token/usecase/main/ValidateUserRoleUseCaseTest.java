package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.main;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.UnauthorizedException;
import com.progressoft.aiva.induction.money.transfer.core.user.embeded.entity.UserType;
import com.progressoft.aiva.induction.money.transfer.core.user.identity.UserIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.dao.UserTokenDao;
import com.progressoft.aiva.induction.money.transfer.core.user.token.embeded.entity.TokenStatus;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.request.ValidateUserRoleRequest;
import com.progressoft.aiva.induction.money.transfer.core.user.token.identity.UserTokenIdentity;
import com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.errors.UserTokenErrors;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ValidateUserRoleUseCaseTest {

    @Mock
    private UserTokenDao userTokenDao;

    @Mock
    private UserTokenIdentity userToken;

    @Mock
    private UserIdentity user;

    @InjectMocks
    private ValidateUserRoleUseCase validateUserRoleUseCase;

    @Test
    void givenActiveTokenWithMatchingRole_whenExecute_thenReturnNormally() {
        // Given
        String token = "token-123";
        ValidateUserRoleRequest request = new ValidateUserRoleRequest(token, UserType.ADMIN);

        when(userTokenDao.findByUuidAndStatus(token, TokenStatus.ACTIVE)).thenReturn(Optional.of(userToken));
        when(userToken.getUser()).thenReturn(user);
        when(user.getType()).thenReturn(UserType.ADMIN);

        // When
        validateUserRoleUseCase.execute(request);

        // Then
        verify(userTokenDao).findByUuidAndStatus(token, TokenStatus.ACTIVE);
        verify(userToken).getUser();
    }

    @Test
    void givenMissingToken_whenExecute_thenThrowUnauthorizedExceptionWithUserTokenNotFound() {
        // Given
        String token = "missing-token";
        ValidateUserRoleRequest request = new ValidateUserRoleRequest(token, UserType.CUSTOMER);

        when(userTokenDao.findByUuidAndStatus(token, TokenStatus.ACTIVE)).thenReturn(Optional.empty());

        // When
        UnauthorizedException actual = assertThrows(UnauthorizedException.class,
                () -> validateUserRoleUseCase.execute(request));

        // Then
        assertEquals(UserTokenErrors.USER_TOKEN_NOT_FOUND, actual.getError());
        verify(userTokenDao).findByUuidAndStatus(token, TokenStatus.ACTIVE);
    }

    @Test
    void givenActiveTokenWithDifferentRole_whenExecute_thenThrowUnauthorizedExceptionWithUserDoesNotHavePermission() {
        // Given
        String token = "token-456";
        ValidateUserRoleRequest request = new ValidateUserRoleRequest(token, UserType.ADMIN);

        when(userTokenDao.findByUuidAndStatus(token, TokenStatus.ACTIVE)).thenReturn(Optional.of(userToken));
        when(userToken.getUser()).thenReturn(user);
        when(user.getType()).thenReturn(UserType.CUSTOMER);

        // When
        UnauthorizedException actual = assertThrows(UnauthorizedException.class,
                () -> validateUserRoleUseCase.execute(request));

        // Then
        assertEquals(UserTokenErrors.USER_DOSE_NOT_HAVE_PERMISSION, actual.getError());
        verify(userTokenDao).findByUuidAndStatus(token, TokenStatus.ACTIVE);
    }


}