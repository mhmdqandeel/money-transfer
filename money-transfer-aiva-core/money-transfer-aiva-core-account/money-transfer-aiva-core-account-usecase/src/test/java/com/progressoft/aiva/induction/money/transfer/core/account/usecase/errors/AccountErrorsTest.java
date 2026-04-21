package com.progressoft.aiva.induction.money.transfer.core.account.usecase.errors;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author By **Saif Al-Naimat**
 * @at **13:17, Tuesday, 4/21/26**
 */
class AccountErrorsTest {

    @Test
    void givenAccountNotFound_whenRetrieved_thenHasCorrectCodeAndMessage() {
        AccountErrors error = AccountErrors.ACCOUNT_NOT_FOUND;

        assertEquals("MT-ACNT-1000", error.getCode());
        assertEquals("Account not Found", error.getMessage());
    }


    @Test
    void givenAccountErrors_whenRetrieved_thenAllCodesAreUnique() {
        long uniqueCodeCount = java.util.Arrays.stream(AccountErrors.values())
                .map(AccountErrors::getCode)
                .distinct()
                .count();

        assertEquals(AccountErrors.values().length, uniqueCodeCount, "All error codes should be unique");
    }

}