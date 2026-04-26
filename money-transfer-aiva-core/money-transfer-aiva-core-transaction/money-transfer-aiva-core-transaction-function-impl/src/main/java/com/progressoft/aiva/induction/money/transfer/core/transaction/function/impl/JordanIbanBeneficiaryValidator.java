package com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.errors.TransactionErrors;
import org.iban4j.CountryCode;
import org.iban4j.Iban;
import org.iban4j.IbanValidator;

/**
 * @author rashedalmaaitah
 * @since 4/16/26
 */
public class JordanIbanBeneficiaryValidator implements BeneficiaryValidator {
    private static final IbanValidator IBAN_VALIDATOR = IbanValidator.builder().build();

    @Override
    public BeneficiaryType type() {
        return BeneficiaryType.IBAN;
    }

    @Override
    public void validate(String input) {
        boolean isValid = IBAN_VALIDATOR.isValid(input);

        if (!isValid) {
            throw new BadRequestException(TransactionErrors.INVALID_IBAN);
        }

        Iban iban = Iban.valueOf(input);
        if (!iban.getCountryCode().equals(CountryCode.JO)) {
            throw new BadRequestException(TransactionErrors.NOT_JORDANIAN_IBAN);
        }
    }
}
