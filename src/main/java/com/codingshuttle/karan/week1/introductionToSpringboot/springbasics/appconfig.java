package com.codingshuttle.karan.week1.introductionToSpringboot.springbasics;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class appconfig {

    @Bean
    Apple getApple(){
        return new Apple();
    }
}
