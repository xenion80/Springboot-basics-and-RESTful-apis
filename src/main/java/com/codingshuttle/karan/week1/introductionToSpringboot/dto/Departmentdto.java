package com.codingshuttle.karan.week1.introductionToSpringboot.dto;

import com.codingshuttle.karan.week1.introductionToSpringboot.annotation.passwordvalidation;
import com.codingshuttle.karan.week1.introductionToSpringboot.annotation.primenoValidation;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.PrePersist;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Departmentdto {
    private long id;
    private String title;
    private boolean isActive;
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime createdAt;
   @passwordvalidation
    private String password;
   @primenoValidation
   private Integer chkprime;

}