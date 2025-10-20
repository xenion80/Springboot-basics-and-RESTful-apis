package com.codingshuttle.karan.week1.introductionToSpringboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication

public class IntroductionToSpringbootApplication implements CommandLineRunner {
//    @Autowired
//    Apple obj;
    @Autowired
  DBservice dbservice;

	public static void main(String[] args) {
		SpringApplication.run(IntroductionToSpringbootApplication.class, args);



	}

    @Override
    public void run(String... args) throws Exception {
      //  obj.eatApple();
        System.out.println(dbservice.getdata());

    }
}
