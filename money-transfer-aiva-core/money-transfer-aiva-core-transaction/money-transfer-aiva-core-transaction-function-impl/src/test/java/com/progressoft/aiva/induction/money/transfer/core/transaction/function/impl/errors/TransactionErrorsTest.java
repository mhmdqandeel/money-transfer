package com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.errors;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * @author By **Saif Al-Naimat**
 * @at **12:00, Monday, 4/20/26**
 */
class TransactionErrorsTest {

    @Test
    void givenFormatAliasLengthInvalid_whenRetrieved_thenHasCorrectCodeAndMessage() {
        TransactionErrors error = TransactionErrors.FORMAT_ALIAS_LENGTH_INVALID;

        assertEquals("MT-TRNS-FUNC-1000", error.getCode());
        assertEquals("Alias length should be between %s and %s", error.getMessage());
    }

    @Test
    void givenAliasMustBeUpperCase_whenRetrieved_thenHasCorrectCodeAndMessage() {
        TransactionErrors error = TransactionErrors.ALIAS_MUST_BE_UPPER_CASE;

        assertEquals("MT-TRNS-FUNC-2000", error.getCode());
        assertEquals("Alias must be in upper case", error.getMessage());
    }

    @Test
    void givenAliasMustStartWithLetter_whenRetrieved_thenHasCorrectCodeAndMessage() {
        TransactionErrors error = TransactionErrors.ALIAS_MUST_START_WITH_LETTER;

        assertEquals("MT-TRNS-FUNC-3000", error.getCode());
        assertEquals("Alias must start with letter", error.getMessage());
    }

    @Test
    void givenAliasMustBeAlphanumeric_whenRetrieved_thenHasCorrectCodeAndMessage() {
        TransactionErrors error = TransactionErrors.ALIAS_MUST_BE_ALPHANUMERIC;

        assertEquals("MT-TRNS-FUNC-4000", error.getCode());
        assertEquals("Alias must only contain letters and numbers", error.getMessage());
    }

    @Test
    void givenInvalidIban_whenRetrieved_thenHasCorrectCodeAndMessage() {
        TransactionErrors error = TransactionErrors.INVALID_IBAN;

        assertEquals("MT-TRNS-FUNC-5000", error.getCode());
        assertEquals("Invalid IBAN", error.getMessage());
    }

    @Test
    void givenNotJordanianIban_whenRetrieved_thenHasCorrectCodeAndMessage() {
        TransactionErrors error = TransactionErrors.NOT_JORDANIAN_IBAN;

        assertEquals("MT-TRNS-FUNC-6000", error.getCode());
        assertEquals("Not a Jordanian IBAN", error.getMessage());
    }

    @Test
    void givenNotJordanianMobileNumber_whenRetrieved_thenHasCorrectCodeAndMessage() {
        TransactionErrors error = TransactionErrors.NOT_JORDANIAN_MOBILE_NUMBER;

        assertEquals("MT-TRNS-FUNC-7000", error.getCode());
        assertEquals("Invalid Jordanian number", error.getMessage());
    }

    @Test
    void givenInvalidAmount_whenRetrieved_thenHasCorrectCodeAndMessage() {
        TransactionErrors error = TransactionErrors.INVALID_AMOUNT;

        assertEquals("MT-TRNS-FUNC-8000", error.getCode());
        assertEquals("Invalid amount value", error.getMessage());
    }


    @Test
    void givenTransactionErrors_whenRetrieved_thenAllCodesAreUnique() {
        long uniqueCodeCount = java.util.Arrays.stream(TransactionErrors.values())
                .map(TransactionErrors::getCode)
                .distinct()
                .count();

        assertEquals(TransactionErrors.values().length, uniqueCodeCount, "All error codes should be unique");
    }

}