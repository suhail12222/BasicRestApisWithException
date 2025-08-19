package com.SpringbootStating.starting.ANNOTATIONS;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD,ElementType.PARAMETER})
@Constraint(validatedBy={EmployeeAgeValidator.class})
public @interface EmployeeAgeValidation {
    String message() default "Age should be in Even no";
    Class<?>[] groups()default {};
    Class<? extends Payload>[] payload() default {};
}
