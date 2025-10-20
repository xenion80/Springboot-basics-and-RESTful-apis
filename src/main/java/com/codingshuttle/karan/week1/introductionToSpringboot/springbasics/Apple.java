package com.codingshuttle.karan.week1.introductionToSpringboot.springbasics;


import jakarta.annotation.PostConstruct;

public class Apple {
    void eatApple(){
        System.out.println(" i am eating an apple");
    }
    @PostConstruct
    void something(){
        System.out.println("creating the apple before use");
    }
}
