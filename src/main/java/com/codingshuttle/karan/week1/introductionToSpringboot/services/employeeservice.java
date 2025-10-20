package com.codingshuttle.karan.week1.introductionToSpringboot.services;

import com.codingshuttle.karan.week1.introductionToSpringboot.dto.employeedto;
import com.codingshuttle.karan.week1.introductionToSpringboot.entity.employeeentity;
import com.codingshuttle.karan.week1.introductionToSpringboot.exceptions.ResourceNotFoundException;
import com.codingshuttle.karan.week1.introductionToSpringboot.repository.employeerepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class employeeservice {

    private final employeerepository employeerepository;
    private final ModelMapper Modelmapper;

    public employeeservice(employeerepository employeerepository,ModelMapper Modelmapper) {
        this.employeerepository = employeerepository;
        this.Modelmapper=Modelmapper;
    }

    public Optional<employeedto> getemployeeid(Long employeeid) {
//        Optional<employeeentity> employeeentity = employeerepository.findById(employeeid).orElse(null);
//
//
//        return employeeentity.map(employeeentity1 -> )
        return employeerepository.findById(employeeid).map(employeeentity -> Modelmapper.map(employeeentity, employeedto.class));
    }


    public List<employeedto> getAllEmployees() {
        List<employeeentity> employeeentities=employeerepository.findAll();
        return employeeentities
                .stream()
                .map(employeeentity -> Modelmapper.map(employeeentity,employeedto.class))
                .collect(Collectors.toList());
    }

    public employeedto createnewemployee(employeedto inputemployee) {
        employeeentity tosaveEntity=Modelmapper.map(inputemployee,employeeentity.class);
        employeeentity savedemployeeentity= employeerepository.save(tosaveEntity);
        return Modelmapper.map(savedemployeeentity,employeedto.class);

    }

    public employeedto updateemployeebyid(Long employeeid, employeedto dto) {
        employeeentity existing = employeerepository.findById(employeeid).orElse(null);
       isExistsByEmployeeId(employeeid) ;


        if (existing != null) {
            // Update existing employee
            existing.setName(dto.getName());
            existing.setEmail(dto.getEmail());
            existing.setAge(dto.getAge());
            existing.setDateofjoining(dto.getDateofjoining());
            existing.setActive(dto.getActive());
            employeeentity saved = employeerepository.save(existing);
            return Modelmapper.map(saved, employeedto.class);
        } else {
            // Create new employee if not found
            employeeentity newEntity = Modelmapper.map(dto, employeeentity.class);
            newEntity.setId(null); // Let Hibernate generate a new ID
            employeeentity saved = employeerepository.save(newEntity);
            return Modelmapper.map(saved, employeedto.class);
        }
    }

    public void isExistsByEmployeeId(Long employeeid){

        boolean exits= employeerepository.existsById(employeeid) ;
        if(!exits)throw new ResourceNotFoundException("employee not found with id:"+employeeid);

    }

    public boolean deleteemployeeById(Long employeeid) {
        isExistsByEmployeeId(employeeid) ;
        employeerepository.deleteById(employeeid);
        return true;


    }

    public employeedto updatepartialemployeebyid(Long employeeid, Map<String, Object> updates) {
        isExistsByEmployeeId(employeeid);
        employeeentity employeeentity=employeerepository.findById(employeeid).get();
        updates.forEach((key,value)->{
            Field fieldtobeupdated=ReflectionUtils.findField(employeeentity.class,key);
            fieldtobeupdated.setAccessible(true);
            ReflectionUtils.setField(fieldtobeupdated,employeeentity,value);
        });
        return Modelmapper.map(employeerepository.save(employeeentity),employeedto.class);
    }
}
