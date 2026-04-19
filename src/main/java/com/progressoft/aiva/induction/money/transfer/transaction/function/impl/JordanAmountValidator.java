package com.progressoft.aiva.induction.money.transfer.transaction.function.impl;

import com.progressoft.aiva.induction.money.transfer.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.transaction.errors.TransactionErrors;
import com.progressoft.aiva.induction.money.transfer.transaction.function.AmountValidator;

import java.math.BigDecimal;

import static com.progressoft.aiva.induction.money.transfer.transaction.errors.TransactionErrors.INVALID_AMOUNT;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
public class JordanAmountValidator implements AmountValidator {

    private static final BigDecimal MIN_AMOUNT = BigDecimal.ONE;
    private static final BigDecimal MAX_AMOUNT = BigDecimal.valueOf(5000);


    @Override
    public void validate(BigDecimal amount) {
        if (amount.compareTo(MIN_AMOUNT) < 0
                || amount.compareTo(MAX_AMOUNT) > 0) {
            throw new BadRequestException(TransactionErrors.INVALID_AMOUNT);
        }
    }
}
