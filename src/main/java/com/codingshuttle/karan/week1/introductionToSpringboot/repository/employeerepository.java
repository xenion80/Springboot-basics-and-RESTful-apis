package com.codingshuttle.karan.week1.introductionToSpringboot.repository;

import com.codingshuttle.karan.week1.introductionToSpringboot.entity.employeeentity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface employeerepository extends JpaRepository<employeeentity,Long> {

}
