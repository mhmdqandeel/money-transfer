package com.progressoft.aiva.induction.money.transfer.core.user.usecase.errors;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UserErrorsTest {

    @Test
    void givenUserNotFound_whenRetrieved_thenHasCorrectCodeAndMessage() {
        UserErrors error = UserErrors.USER_NOT_FOUND;

        assertEquals("MT-USER-UCASE-1000", error.getCode());
        assertEquals("User not found", error.getMessage());
    }

    @Test
    void givenPasswordNotMatch_whenRetrieved_thenHasCorrectCodeAndMessage() {
        UserErrors error = UserErrors.PASSWORD_NOT_MATCH;

        assertEquals("MT-USER-UCASE-2000", error.getCode());
        assertEquals("Password not match", error.getMessage());
    }

    @Test
    void givenUserErrors_whenRetrieved_thenAllCodesAreUnique() {
        long uniqueCodeCount = java.util.Arrays.stream(UserErrors.values())
                .map(UserErrors::getCode)
                .distinct()
                .count();

        assertEquals(UserErrors.values().length, uniqueCodeCount,
                "All error codes should be unique");
    }
}