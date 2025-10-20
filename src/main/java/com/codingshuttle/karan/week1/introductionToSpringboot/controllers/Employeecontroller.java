package com.codingshuttle.karan.week1.introductionToSpringboot.controllers;

import com.codingshuttle.karan.week1.introductionToSpringboot.dto.employeedto;
import com.codingshuttle.karan.week1.introductionToSpringboot.exceptions.ResourceNotFoundException;
import com.codingshuttle.karan.week1.introductionToSpringboot.services.employeeservice;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping(path="/employees")
public class Employeecontroller {
//    @GetMapping(path ="/getsecretmessage")
//    String secretmessage(){
//        return "secret message:af@kjhka";
//    }
    private employeeservice employeeservice;

    public Employeecontroller(employeeservice employeeservice) {
        this.employeeservice = employeeservice;
    }

//    public Employeecontroller(employeerepository employeerepository) {
//        this.employeerepository = employeerepository;
//    }

    @GetMapping("/{employeeid}")
    public ResponseEntity<employeedto> getemplyoeeid(@PathVariable(name= "employeeid")Long id){
        Optional<employeedto> employeedto= employeeservice.getemployeeid(id);
        return employeedto
                .map(employeedto1 -> ResponseEntity.ok(employeedto1))
                .orElseThrow(()->new ResourceNotFoundException("employee not found with id:+"+id));

    }



    @GetMapping
    public ResponseEntity<List<employeedto>> getAllEmployees(@RequestParam(required = false) Integer age,
    @RequestParam(required = false) String sortBy){
        return ResponseEntity.ok(employeeservice.getAllEmployees());
    }
    @PostMapping
    public ResponseEntity<employeedto> createnewemployee(@RequestBody @Valid employeedto inputemployee){

       employeedto Savedemployee=  employeeservice.createnewemployee(inputemployee);
       return new ResponseEntity<>(Savedemployee, HttpStatus.CREATED);
    }
    @PutMapping(path = "/{employeeid}")
    public ResponseEntity<employeedto> updateemployeebyid(@RequestBody @Valid employeedto employeedto,@PathVariable Long employeeid){
        return ResponseEntity.ok(employeeservice.updateemployeebyid(employeeid,employeedto));
    }
    @DeleteMapping(path = "/{employeeid}")
    public ResponseEntity<Boolean> deleteemployeeById(@PathVariable Long employeeid){
        boolean gotDeleted=employeeservice.deleteemployeeById(employeeid);
        if(gotDeleted)return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }
    @PatchMapping(path ="/{employeeid}" )
    public ResponseEntity<employeedto> updatepartialemployeeById(@RequestBody Map<String,Object>updates,
                                                 @PathVariable Long employeeid){
        employeedto employeedto=employeeservice.updatepartialemployeebyid(employeeid,updates);
        if(employeedto==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeedto);
    }
}
