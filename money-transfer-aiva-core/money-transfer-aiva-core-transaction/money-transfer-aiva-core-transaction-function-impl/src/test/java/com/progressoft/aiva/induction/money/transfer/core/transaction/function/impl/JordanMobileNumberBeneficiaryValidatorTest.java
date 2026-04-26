package com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.errors.TransactionErrors;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JordanMobileNumberBeneficiaryValidatorTest {

    private static BeneficiaryValidator validator;

    @BeforeAll
    static void setUp() {
        validator = new JordanMobileNumberBeneficiaryValidator();
    }

    @ParameterizedTest
    @ValueSource(strings = {"00123161545678",
            "009625",
            "00962709172615",
            "abc",
            "00962719172615",
            "00962729172615",
            "00962739172615",
            "00962749172615",
            "00962759172615",
            "00962769172615",
            "009627785452222222"})
    void givenInvalidJordanianMobileNumber_whenValidate_thenThrowException(String value) {
        BadRequestException exception = assertThrows(BadRequestException.class, () -> validator.validate(value));
        assertEquals(TransactionErrors.NOT_JORDANIAN_MOBILE_NUMBER, exception.getError());
    }

    @ParameterizedTest
    @ValueSource(strings = {"00962779172615", "00962789172615", "00962799172615",})
    void givenValidJordanianMobileNumber_whenValidate_thenDoseNotThrow(String value) {
        assertDoesNotThrow(() -> validator.validate(value));
    }
}