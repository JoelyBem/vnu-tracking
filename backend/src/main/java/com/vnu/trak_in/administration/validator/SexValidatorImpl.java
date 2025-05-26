package com.vnu.trak_in.administration.validator;

import com.vnu.trak_in.user.entity.Sex;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SexValidatorImpl implements ConstraintValidator<SexValidator, Sex> {
    private String s;

    @Override
    public void initialize(SexValidator constraintAnnotation) {

        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(Sex sex, ConstraintValidatorContext constraintValidatorContext) {
        if (sex == null) {
            return true;
        }
        return false;
    }
}
