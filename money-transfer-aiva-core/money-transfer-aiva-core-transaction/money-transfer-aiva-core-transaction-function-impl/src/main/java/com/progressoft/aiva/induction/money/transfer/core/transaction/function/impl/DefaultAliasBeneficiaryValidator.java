package com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl;


import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.InvalidConfigurationException;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.DefaultErrorMessage;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.errors.TransactionErrors;

public class DefaultAliasBeneficiaryValidator implements BeneficiaryValidator {

    private final int minLength;
    private final int maxLength;

    public DefaultAliasBeneficiaryValidator(int minLength, int maxLength) {
        if (minLength > maxLength) {
            throw new InvalidConfigurationException(DefaultErrorMessage.of("", "Max length must be grater then min length"));
        }
        if (minLength <= 0) {
            throw new InvalidConfigurationException(DefaultErrorMessage.of("", "Max length and min length must be grater than zero"));
        }
        this.minLength = minLength;
        this.maxLength = maxLength;
    }

    @Override
    public BeneficiaryType type() {
        return BeneficiaryType.ALIAS;
    }

    @Override
    public void validate(String input) {
        if (input.length() < minLength || input.length() > maxLength) {
            throw new BadRequestException(TransactionErrors.FORMAT_ALIAS_LENGTH_INVALID, minLength, maxLength);
        }

        if (!input.equals(input.toUpperCase())) {
            throw new BadRequestException(TransactionErrors.ALIAS_MUST_BE_UPPER_CASE);
        }

        if (!Character.isLetter(input.charAt(0))) {
            throw new BadRequestException(TransactionErrors.ALIAS_MUST_START_WITH_LETTER);
        }

        if (!isAlphanumeric(input)) {
            throw new BadRequestException(TransactionErrors.ALIAS_MUST_BE_ALPHANUMERIC);
        }
    }

    private boolean isAlphanumeric(String alias) {
        for (char c : alias.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                return false;
            }
        }
        return true;
    }
}
