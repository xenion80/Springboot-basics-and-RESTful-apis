package com.codingshuttle.karan.week1.introductionToSpringboot.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

//persistence layer week 2 lec 3
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "employees")
public class employeeentity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private LocalDate dateofjoining;
    private Boolean active;
    private String role;
    private Double salary;


//    public void setId(Long id) {
//        Id = id;
//    }
}
