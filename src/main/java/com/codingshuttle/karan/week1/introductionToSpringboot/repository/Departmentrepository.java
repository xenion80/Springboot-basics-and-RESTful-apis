package com.codingshuttle.karan.week1.introductionToSpringboot.repository;

import com.codingshuttle.karan.week1.introductionToSpringboot.entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Departmentrepository extends JpaRepository<DepartmentEntity,Long> {
}
