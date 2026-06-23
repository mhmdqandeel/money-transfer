package com.progressoft.aiva.induction.money.transfer.core.shared.usecase.validate;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Retention(RUNTIME)
@Target({ElementType.FIELD})
@Constraint(validatedBy = ValidEnumValidator.class)
public @interface ValidEnum {
    Class<? extends Enum<?>> enumClass();

    String message() default "{MT.TRANSFER.ValidEnum.message}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
