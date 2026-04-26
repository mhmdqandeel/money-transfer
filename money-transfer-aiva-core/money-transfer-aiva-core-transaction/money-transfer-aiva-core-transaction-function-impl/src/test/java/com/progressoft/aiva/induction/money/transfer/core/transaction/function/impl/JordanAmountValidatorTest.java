package com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.AmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.errors.TransactionErrors;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
class JordanAmountValidatorTest {


    @ParameterizedTest
    @ValueSource(longs = {-1, 0, 5001})
    void givenInvalidAmount_whenValidate_thenThrowException(long amount) {
        BigDecimal invalidAmount = BigDecimal.valueOf(amount);

        AmountValidator validator = new JordanAmountValidator();

        BadRequestException ex = assertThrows(BadRequestException.class, () -> validator.validate(invalidAmount));

        assertEquals(TransactionErrors.INVALID_AMOUNT, ex.getError());
    }

    @ParameterizedTest
    @ValueSource(longs = {1, 200, 5000})
    void givenValidAmount_whenValidate_thenSucceed(long amount) {
        BigDecimal validAmount = BigDecimal.valueOf(amount);

        AmountValidator validator = new JordanAmountValidator();

        assertDoesNotThrow(() -> validator.validate(validAmount));
    }
}