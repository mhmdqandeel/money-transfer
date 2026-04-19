package com.progressoft.aiva.induction.money.transfer.transaction.function.impl;

import com.progressoft.aiva.induction.money.transfer.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.transaction.function.BeneficiaryValidator;

public class DefaultAliasBeneficiaryValidator implements BeneficiaryValidator {

    private final int minLength;
    private final int maxLength;

    public DefaultAliasBeneficiaryValidator(int minLength, int maxLength) {
        if (minLength > maxLength) {
            throw new IllegalStateException("Max length must be grater then min length");
        }
        if (minLength <= 0) {
            throw new IllegalStateException("Max length and min length must be grater than zero");
        }
        this.minLength = minLength;
        this.maxLength = maxLength;
    }

    @Override
    public void validate(String input) {
        if (input.length() < minLength || input.length() > maxLength) {
            throw new BadRequestException(String.format("Alias length should be between %s and %s", minLength, maxLength));
        }

        if (!input.equals(input.toUpperCase())) {
            throw new BadRequestException("Alias must be in upper case");
        }

        if (!Character.isLetter(input.charAt(0))) {
            throw new BadRequestException("Alias must start with letter");
        }

        if (!isAlphanumeric(input)) {
            throw new BadRequestException("Alias must only contain letters and numbers");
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
