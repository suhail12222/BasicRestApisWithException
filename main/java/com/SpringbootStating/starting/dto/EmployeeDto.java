package com.SpringbootStating.starting.dto;

import com.SpringbootStating.starting.ANNOTATIONS.EmployeeAgeValidation;
import jakarta.validation.Constraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {

    private int id;
    private String name;

    private String role;
    private String adress;
    private String email;
    private int age;
    private String phno;
}
