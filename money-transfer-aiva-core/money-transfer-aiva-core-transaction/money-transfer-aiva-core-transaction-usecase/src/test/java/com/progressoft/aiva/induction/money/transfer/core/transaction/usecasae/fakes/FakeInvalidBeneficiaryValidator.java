package com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.DefaultErrorMessage;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;

/**
 * @author rashedalmaaitah
 * @since 4/22/26
 */
public class FakeInvalidBeneficiaryValidator implements BeneficiaryValidator {
    @Override
    public BeneficiaryType type() {
        return BeneficiaryType.ALIAS;
    }

    @Override
    public void validate(String input) {
        throw new BadRequestException(DefaultErrorMessage.of("INVALID_BENEFICIARY", "MESSAGE"));
    }
}
