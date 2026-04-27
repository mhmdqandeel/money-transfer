package com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes;

import com.progressoft.aiva.induction.money.transfer.core.transaction.function.AmountValidator;
import lombok.Getter;

import java.math.BigDecimal;

/**
 * @author rashedalmaaitah
 * @since 4/22/26
 */
@Getter
public class FakeValidAmountValidator implements AmountValidator {
    private int validateCounter;
    private BigDecimal capturedAmount;

    @Override
    public void validate(BigDecimal amount) {
        // Do Nothing
        validateCounter++;
        capturedAmount = amount;
    }
}
