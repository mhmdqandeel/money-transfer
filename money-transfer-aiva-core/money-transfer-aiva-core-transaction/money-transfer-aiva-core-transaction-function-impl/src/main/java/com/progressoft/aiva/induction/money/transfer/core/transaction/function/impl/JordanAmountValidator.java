package com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl;


import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.AmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.errors.TransactionErrors;

import java.math.BigDecimal;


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
