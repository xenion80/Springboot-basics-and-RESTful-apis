package com.codingshuttle.karan.week1.introductionToSpringboot.services;

import com.codingshuttle.karan.week1.introductionToSpringboot.dto.Departmentdto;
import com.codingshuttle.karan.week1.introductionToSpringboot.entity.DepartmentEntity;
import com.codingshuttle.karan.week1.introductionToSpringboot.exceptions.ResourceNotFoundException;
import com.codingshuttle.karan.week1.introductionToSpringboot.repository.Departmentrepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DepartmentService {
    private final Departmentrepository departmentrepository;
    private final ModelMapper modelMapper;

    public DepartmentService(Departmentrepository departmentrepository, ModelMapper modelMapper) {
        this.departmentrepository = departmentrepository;
        this.modelMapper = modelMapper;
    }

    public  Optional<Departmentdto> getdepartmentbyid(Long departmentid) {
        return departmentrepository.findById(departmentid).map(departmentEntity -> modelMapper.map(departmentEntity,Departmentdto.class));

    }

    public List<Departmentdto> getallDepartment() {
        List<DepartmentEntity> departmentEntities=departmentrepository.findAll();
        return departmentEntities.stream()
                .map(departmentEntity -> modelMapper.map(departmentEntity,Departmentdto.class))
                .collect(Collectors.toList());
    }

    public  Departmentdto createnewDepartmemnt(Departmentdto inputdepartmentdto) {
        DepartmentEntity tosaveentity=modelMapper.map(inputdepartmentdto,DepartmentEntity.class);
        DepartmentEntity saveentity=departmentrepository.save(tosaveentity);
        return modelMapper.map(saveentity,Departmentdto.class);
    }

    public  Departmentdto updatingDepartment(Departmentdto departmentdto, Long departmentid) {
         DepartmentEntity existdepart=isexistingdepartment(departmentid);

             existdepart.setActive(departmentdto.isActive());
             existdepart.setTitle(departmentdto.getTitle());
             DepartmentEntity saved=departmentrepository.save(existdepart);
             return modelMapper.map(saved,Departmentdto.class);

    }

    public  boolean deleteDepartment(Long departmentid) {
        isexistingdepartment(departmentid);
        departmentrepository.deleteById(departmentid);
        return true;
    }
    public DepartmentEntity isexistingdepartment(Long departmentid){
       return departmentrepository.findById(departmentid).orElseThrow(()->new ResourceNotFoundException("the department is not existent"+departmentid));

    }
}
