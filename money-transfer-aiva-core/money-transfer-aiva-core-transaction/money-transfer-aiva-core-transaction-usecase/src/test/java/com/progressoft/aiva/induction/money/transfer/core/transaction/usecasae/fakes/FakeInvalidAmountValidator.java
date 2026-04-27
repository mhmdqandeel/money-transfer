package com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.DefaultErrorMessage;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.AmountValidator;

import java.math.BigDecimal;

/**
 * @author rashedalmaaitah
 * @since 4/22/26
 */
public class FakeInvalidAmountValidator implements AmountValidator {
    @Override
    public void validate(BigDecimal amount) {
        throw new BadRequestException(DefaultErrorMessage.of("INVALID_AMNT", "Invalid Amount"));
    }
}
