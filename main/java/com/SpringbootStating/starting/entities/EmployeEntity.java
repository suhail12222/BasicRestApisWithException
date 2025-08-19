package com.SpringbootStating.starting.entities;

import com.SpringbootStating.starting.ANNOTATIONS.EmployeeAgeValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name="employees")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class EmployeEntity {
    @Id//indicate that this field is the primary key of the entity needed or table
    @GeneratedValue(strategy = GenerationType.AUTO)//means that the database will automatically generate a unique ID for each employee
    private int id;

    private String name;
@Pattern(regexp="^(ADMI|USER|DEVELOPER|TESTER|DEVOPS)$")
    private String role;
    @JsonProperty("adress")
    private String adress;

    @JsonProperty("email")
    private String email;
//    @JsonProperty("age")
//    @EmployeeAgeValidation
    @Positive
    private int age;
    // for phone number as unique identifier we can use @Column annotation with unique=true
 @JsonProperty("phno")
    private String phno;
}
