package com.re.ss8bai3;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenValidator implements ConstraintValidator<MultipleOfTen, Long> {

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {

        if (value == null) {
            return true;
        }

        boolean isEnough = value >= 50000;
        boolean isMultiple = (value % 10000 == 0);

        return isEnough && isMultiple;
    }
}