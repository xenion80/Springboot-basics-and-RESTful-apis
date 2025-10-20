package com.codingshuttle.karan.week1.introductionToSpringboot.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class Employeerolevalidator implements ConstraintValidator <employeeroleValidation,String>{
    @Override
    public boolean isValid(String inputRole, ConstraintValidatorContext constraintValidatorContext) {
        if(inputRole==null)return false;
        List<String> role=List.of("USER","ADMIN");
        return role.contains(inputRole);
    }
}
