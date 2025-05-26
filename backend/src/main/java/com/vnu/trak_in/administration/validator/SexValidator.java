package com.vnu.trak_in.administration.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = SexValidatorImpl.class)
public @interface SexValidator {
    String message() default "Should be 'M' or 'F'";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
