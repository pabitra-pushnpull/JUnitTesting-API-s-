package com.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.security.model.EmployeeModel;

public interface EmployeeRepository extends JpaRepository<EmployeeModel, Integer>{

}
