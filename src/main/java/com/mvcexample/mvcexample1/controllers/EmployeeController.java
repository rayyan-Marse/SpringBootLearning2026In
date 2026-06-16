package com.mvcexample.mvcexample1.controllers;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mvcexample.mvcexample1.dto.EmployeeDTO;
import com.mvcexample.mvcexample1.entities.EmployeeEntity;
import com.mvcexample.mvcexample1.repositories.EmployeeRespository;
import com.mvcexample.mvcexample1.services.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {


    // EmployeeRespository employeeRespository;
    
    // public EmployeeController(EmployeeRespository employeeRespository) {
    //     this.employeeRespository = employeeRespository;
    // }

    EmployeeService employeeService;
    

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path="/welcome")
    public String learning(){
        return "first MVC learning";
    }

    // @GetMapping("/{employeeId}")
    // public EmployeeDTO getEmployeeById(@PathVariable(name = "employeeId") Long id){
    //     return new EmployeeDTO(id,"rayyan","rayyansto@gmail.com",27,"Programmer",2000.0,LocalDate.of(2026,04,15),true);
    // }

    @GetMapping("/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable(name = "employeeId") Long id){
       return employeeService.findById(id).orElse(null);

    }


    @GetMapping()
    public List<EmployeeDTO> getDetails(@RequestParam(required = false) Integer age,@RequestParam(required = false) String gender){
        return employeeService.findAll();
    }

    // @PostMapping()
    // public EmployeeDTO createEmployee(@RequestBody EmployeeDTO employeeDTO){
    //     employeeDTO.setId(123L);
    //     return employeeDTO;
    // }

    @PostMapping()
    public EmployeeDTO createEmployee(@RequestBody EmployeeDTO employeeDTO){
            return employeeService.save(employeeDTO);
    }

    @PutMapping(path = "/{employeeId}")
    public EmployeeDTO updateEmployee(@RequestBody EmployeeDTO employeeDTO, @PathVariable Long employeeId){
        return employeeService.updateEmployee(employeeId,employeeDTO);
    }

    @DeleteMapping(path = "/{EmployeeId}")
    public boolean deleteEmployeeById(@PathVariable Long EmployeeId){
        return employeeService.deleteEmployeeById(EmployeeId);
    }

}
