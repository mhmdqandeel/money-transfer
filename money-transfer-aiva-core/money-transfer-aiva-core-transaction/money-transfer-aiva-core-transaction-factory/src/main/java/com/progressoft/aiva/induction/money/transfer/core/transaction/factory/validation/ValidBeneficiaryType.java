package com.progressoft.aiva.induction.money.transfer.core.transaction.factory.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Retention(RUNTIME)
@Target({ElementType.FIELD})
@Constraint(validatedBy = BeneficiaryTypeValidator.class)
public @interface ValidBeneficiaryType {
    String message() default "{MT.TRANSFER.ValidBeneficiaryType.message}";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}