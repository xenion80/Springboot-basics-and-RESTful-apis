package com.codingshuttle.karan.week1.introductionToSpringboot.springbasics;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="deploy.env",havingValue="development")
public class DevDB implements DB {

    public String getdata(){
        return "dev data";
    }
}
