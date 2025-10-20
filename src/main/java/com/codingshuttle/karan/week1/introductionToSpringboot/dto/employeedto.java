package com.codingshuttle.karan.week1.introductionToSpringboot.dto;

import com.codingshuttle.karan.week1.introductionToSpringboot.annotation.employeeroleValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
//presentation layer lec 2 week 3
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class employeedto {

    private Long id;


    @NotBlank(message = "name of employee cannot be empty")
    @Size(min = 3,max = 20, message = "number of characters in name should be in range:[3,20] ")
    private String name;

    @NotBlank(message = "role of employee cannot be blank")
    @Email(message = "email should be valid for fuck sake")
    private String email;

    @NotNull(message = "age of employee cannot be blank")
    @Max(value = 80, message = "age cannot be greater than 80")
    @Min(value = 18,message = "thats a motherfucking minor")
    private Integer age;

//    @Pattern(regexp ="^(ADMIN|USER)",message = "Role can be either be user or admin")
    @employeeroleValidation
    @NotBlank(message = "role of employee cannot be blank")
    private String role;//admin ,user

    @NotNull(message ="salary of an employee should not be null" )
    @Positive(message = "salary of an employee should be positive")
    @Digits(integer = 6,fraction = 2,message = "the salary can be in the form form xxxx.yy")
    @DecimalMax(value = "100000.99")
    @DecimalMin(value = "1000.50")
    private Double salary;

    @PastOrPresent(message = "dateofjoining cannot be in future")
    private LocalDate dateofjoining;

    @AssertTrue(message = "employee should be active")
    private Boolean active;



}
