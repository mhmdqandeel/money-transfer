package com.progressoft.aiva.induction.money.transfer.core.user.token.usecase.errors;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UserTokenErrorsTest {

    @Test
    void givenUserTokenNotFound_whenRetrieved_thenHasCorrectCodeAndMessage() {
        UserTokenErrors error = UserTokenErrors.USER_TOKEN_NOT_FOUND;

        assertEquals("MT-USERTKN-UCASE-1000", error.getCode());
        assertEquals("User token not found", error.getMessage());
    }

    @Test
    void givenUserTokenExpired_whenRetrieved_thenHasCorrectCodeAndMessage() {
        UserTokenErrors error = UserTokenErrors.USER_TOKEN_EXPIRED;

        assertEquals("MT-USERTKN-UCASE-2000", error.getCode());
        assertEquals("User token expired", error.getMessage());
    }

    @Test
    void givenUserTokenIsIdle_whenRetrieved_thenHasCorrectCodeAndMessage() {
        UserTokenErrors error = UserTokenErrors.USER_TOKEN_IS_IDLE;

        assertEquals("MT-USERTKN-UCASE-3000", error.getCode());
        assertEquals("User token is idle", error.getMessage());
    }

    @Test
    void givenUserDoseNotHavePermission_whenRetrieved_thenHasCorrectCodeAndMessage() {
        UserTokenErrors error = UserTokenErrors.USER_DOSE_NOT_HAVE_PERMISSION;

        assertEquals("MT-USERTKN-UCASE-4000", error.getCode());
        assertEquals("User doesn't have permission", error.getMessage());
    }

    @Test
    void givenUserTokenErrors_whenRetrieved_thenAllCodesAreUnique() {
        long uniqueCodeCount = Arrays.stream(UserTokenErrors.values())
                .map(UserTokenErrors::getCode)
                .distinct()
                .count();

        assertEquals(
                UserTokenErrors.values().length,
                uniqueCodeCount,
                "All error codes should be unique"
        );
    }
}