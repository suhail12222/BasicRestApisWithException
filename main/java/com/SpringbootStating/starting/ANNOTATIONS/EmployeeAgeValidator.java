package com.SpringbootStating.starting.ANNOTATIONS;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmployeeAgeValidator implements ConstraintValidator<EmployeeAgeValidation,Integer> {
    @Override
    public boolean isValid(Integer inputAge, ConstraintValidatorContext constraintValidatorContext) {
       if (inputAge%2==0)return true;
       else{
        return false;
    }

    }
}
