package com.codingshuttle.karan.week1.introductionToSpringboot.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.apache.catalina.valves.rewrite.InternalRewriteMap;

public class passwordvalidator implements ConstraintValidator<passwordvalidation,String> {
    private static final String Password_Pattern="^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$";

    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        if(s==null)return false;
        return s.matches(Password_Pattern);


    }
}
