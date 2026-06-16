package com.mvcexample.mvcexample1.services;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

// import com.mvcexample.mvcexample1.config.MapperConfig;
import com.mvcexample.mvcexample1.dto.EmployeeDTO;
import com.mvcexample.mvcexample1.entities.EmployeeEntity;
import com.mvcexample.mvcexample1.repositories.EmployeeRespository;


@Service
public class EmployeeService {

    EmployeeRespository employeeRespository;
    ModelMapper modelMapper;
    

    public EmployeeService(EmployeeRespository employeeRespository,ModelMapper modelMapper) {
        this.employeeRespository = employeeRespository;
        this.modelMapper = modelMapper;
    }

    public Optional<EmployeeDTO> findById(Long id) {
        // EmployeeEntity emEmployeeEntity =  employeeRespository.findById(id).orElse(null);
        // return modelMapper.map(emEmployeeEntity,EmployeeDTO.class);
        return employeeRespository.findById(id).map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class));
    }

 
    public List<EmployeeDTO> findAll() {
        
          return employeeRespository.findAll().stream().map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class)).collect(Collectors.toList());
    }

    public EmployeeDTO save(EmployeeDTO employeeDTO) {
        EmployeeEntity employeeSave = modelMapper.map(employeeDTO, EmployeeEntity.class);
        EmployeeEntity employeeEntity2 = employeeRespository.save(employeeSave);
        return modelMapper.map(employeeEntity2,EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployee(Long employeeId, EmployeeDTO employeeDTO) {
        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO,EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity returnEmployeeEntity = employeeRespository.save(employeeEntity);
        return modelMapper.map(returnEmployeeEntity,EmployeeDTO.class);
    }

    public boolean deleteEmployeeById(Long employeeId) {
        boolean exist = employeeRespository.existsById(employeeId);
        employeeRespository.deleteById(employeeId);
        if(exist)return true;
        return false;
    }

}
