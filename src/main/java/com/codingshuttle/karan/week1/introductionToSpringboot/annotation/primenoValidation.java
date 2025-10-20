package com.codingshuttle.karan.week1.introductionToSpringboot.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD,ElementType.PARAMETER,ElementType.METHOD,ElementType.CONSTRUCTOR})
@Constraint(validatedBy = {primenoValidator.class})
public @interface primenoValidation {

    String message() default "the no is not prime";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
