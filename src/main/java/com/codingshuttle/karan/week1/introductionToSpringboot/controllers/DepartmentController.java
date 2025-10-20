package com.codingshuttle.karan.week1.introductionToSpringboot.controllers;


import com.codingshuttle.karan.week1.introductionToSpringboot.dto.Departmentdto;
import com.codingshuttle.karan.week1.introductionToSpringboot.exceptions.ResourceNotFoundException;
import com.codingshuttle.karan.week1.introductionToSpringboot.services.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/departments")
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/{departmentid}")
    public ResponseEntity<Departmentdto> getdepartmentbyid(@PathVariable Long departmentid){
        Optional<Departmentdto> departmentdto=departmentService.getdepartmentbyid(departmentid);
        return departmentdto
                .map(departmentdto1 -> ResponseEntity.ok(departmentdto1))
                .orElseThrow(()->new ResourceNotFoundException("department not found"));

    }


    @GetMapping
    public ResponseEntity<List<Departmentdto>> getallDepartment(){
        return ResponseEntity.ok(departmentService.getallDepartment());
    }


    @PostMapping
    public ResponseEntity<Departmentdto> createnewDepartmemnt(@RequestBody @Valid Departmentdto inputdepartmentdto){
        Departmentdto savedDepartment=departmentService.createnewDepartmemnt(inputdepartmentdto);
        return new ResponseEntity<>(savedDepartment,HttpStatus.CREATED);

    }


    @PutMapping("/{departmentid}")
    public ResponseEntity<Departmentdto> updatingDepartment(@RequestBody @Valid Departmentdto departmentdto,@PathVariable Long departmentid){
        return ResponseEntity.ok(departmentService.updatingDepartment(departmentdto,departmentid));
    }


    @DeleteMapping("/{departmentid}")
    public ResponseEntity<Boolean> deleteDepartment(@PathVariable Long departmentid){
        boolean deldepartment=departmentService.deleteDepartment(departmentid);
        if(deldepartment)return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();

    }
}
