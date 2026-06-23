package com.progressoft.aiva.induction.money.transfer.core.transaction.factory.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import java.util.Arrays;

public class BeneficiaryTypeValidator implements ConstraintValidator<ValidBeneficiaryType, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return false;
        }

        return Arrays.stream(BeneficiaryType.values())
                .anyMatch(type -> type.name().equalsIgnoreCase(value));
    }
}
