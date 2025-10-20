package com.codingshuttle.karan.week1.introductionToSpringboot.entity;

import jakarta.persistence.*;
import lombok.Data;


import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "departments")
public class DepartmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String title;
    @Column(name = "active", nullable = false)
    private boolean isActive;
    private LocalDateTime createdAt;
    private String password;
    private Integer chkprime;
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();}

}
