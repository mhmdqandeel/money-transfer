package com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.errors.TransactionErrors;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
class JordanIbanBeneficiaryValidatorTest {

    private static BeneficiaryValidator validator;

    @BeforeAll
    static void setUp() {
        validator = new JordanIbanBeneficiaryValidator();
    }

    @Test
    void givenInvalidIban_whenValidate_throwException() {
        String invalidIBan = "invalidIban";

        BadRequestException ex = assertThrows(BadRequestException.class, () -> validator.validate(invalidIBan));
        assertEquals(TransactionErrors.INVALID_IBAN, ex.getError());
    }


    @Test
    void givenNonJoIBAN_whenValidate_thenThrowException() {
        String nonJoValidIBan = "AE460090000000123456789";

        BadRequestException ex = assertThrows(BadRequestException.class, () -> validator.validate(nonJoValidIBan));
        assertEquals(TransactionErrors.NOT_JORDANIAN_IBAN, ex.getError());
    }

    @Test
    void givenValidJoIBAN_whenValidate_thenSucceed() {
        String validJoIban = "JO71CBJO0000000000001234567890";

        assertDoesNotThrow(() -> validator.validate(validJoIban));
    }

}