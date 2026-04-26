package com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.errors.TransactionErrors;

public class JordanMobileNumberBeneficiaryValidator implements BeneficiaryValidator {

    private final static String MOBILE_REGEX = "^009627(7|8|9)\\d{7}$";

    @Override
    public BeneficiaryType type() {
        return BeneficiaryType.MOBILE_NUMBER;
    }

    @Override
    public void validate(String input) {
        if (!input.matches(MOBILE_REGEX)) {
            throw new BadRequestException(TransactionErrors.NOT_JORDANIAN_MOBILE_NUMBER);
        }
    }
}
