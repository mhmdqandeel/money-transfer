package com.progressoft.aiva.induction.money.transfer.transaction.function.impl;

import com.progressoft.aiva.induction.money.transfer.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.transaction.function.BeneficiaryValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
class JordanIbanBeneficiaryValidatorTest {


    @Test
    void givenInvalidIban_whenValidate_throwException() {
        String invalidIBan = "invalidIban";
        BeneficiaryValidator validator = new JordanIbanBeneficiaryValidator();

        BadRequestException ex = assertThrows(BadRequestException.class, () -> validator.validate(invalidIBan));
        assertEquals("Invalid IBAN", ex.getMessage());
    }


    @Test
    void givenNonJoIBAN_whenValidate_thenThrowException() {
        String nonJoValidIBan = "AE460090000000123456789";
        BeneficiaryValidator validator = new JordanIbanBeneficiaryValidator();

        BadRequestException ex = assertThrows(BadRequestException.class, () -> validator.validate(nonJoValidIBan));
        assertEquals("Not a Jordanian IBAN", ex.getMessage());
    }

    @Test
    void givenValidJoIBAN_whenValidate_thenSucceed() {
        String validJoIban = "JO71CBJO0000000000001234567890";
        BeneficiaryValidator validator = new JordanIbanBeneficiaryValidator();

        assertDoesNotThrow(() -> validator.validate(validJoIban));
    }

}