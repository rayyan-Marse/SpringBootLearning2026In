package com.mvcexample.mvcexample1.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mvcexample.mvcexample1.entities.EmployeeEntity;

@Repository
public interface EmployeeRespository extends JpaRepository<EmployeeEntity,Long> {

}
