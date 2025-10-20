package com.codingshuttle.karan.week1.introductionToSpringboot.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class mapperconfig {
    @Bean
    public ModelMapper getModelMapper(){
        return new ModelMapper();
    }
}
