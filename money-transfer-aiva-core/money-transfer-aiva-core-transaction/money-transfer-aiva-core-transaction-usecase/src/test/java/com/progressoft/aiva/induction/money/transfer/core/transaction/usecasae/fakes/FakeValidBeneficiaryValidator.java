package com.progressoft.aiva.induction.money.transfer.core.transaction.usecasae.fakes;

import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import lombok.Getter;

/**
 * @author rashedalmaaitah
 * @since 4/22/26
 */
@Getter
public class FakeValidBeneficiaryValidator implements BeneficiaryValidator {
    private int validateCounter;
    private String capturedInput;

    @Override
    public BeneficiaryType type() {
        return BeneficiaryType.ALIAS;
    }

    @Override
    public void validate(String input) {
        validateCounter++;
        capturedInput = input;
        // Do Nothing
    }
}
