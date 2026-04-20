package com.progressoft.aiva.induction.money.transfer.transaction.function;

import com.progressoft.aiva.induction.money.transfer.transaction.entity.embedded.BeneficiaryType;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
public interface BeneficiaryValidator {

    BeneficiaryType type();

    void validate(String input);
}
