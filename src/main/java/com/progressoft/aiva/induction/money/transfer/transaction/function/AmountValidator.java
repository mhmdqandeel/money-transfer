package com.progressoft.aiva.induction.money.transfer.transaction.function;

import java.math.BigDecimal;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
public interface AmountValidator {
    void validate(BigDecimal amount);
}
