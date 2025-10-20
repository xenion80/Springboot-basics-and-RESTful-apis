package com.codingshuttle.karan.week1.introductionToSpringboot.annotation;

import com.codingshuttle.karan.week1.introductionToSpringboot.exceptions.ResourceNotFoundException;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class primenoValidator implements ConstraintValidator<primenoValidation,Integer> {

    @Override
    public boolean isValid(Integer s, ConstraintValidatorContext constraintValidatorContext) {
        if(s==null){
            throw new ResourceNotFoundException("the no cannot be null");
        }
        for(int i=2;i<s;i++){
            if(s%i==0)return false;
        }
        return true;
    }
}
