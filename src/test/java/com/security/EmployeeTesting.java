package com.security;

import java.util.List;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.security.model.EmployeeModel;
import com.security.repository.EmployeeRepository;
import com.security.service.EmployeeService;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EmployeeTesting {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private EmployeeService employeeService;
	
	@Test
	@Order(1)
	void getAllEmployees() {
		System.out.println(">>>> TEST STARTED Method 1 Get All <<<<");
		
		List<EmployeeModel> allEmp = employeeRepository.findAll();
		System.out.println("All Data : " + allEmp);
		
		System.out.println("-----------------------  THE END  ------------------------");
	}
	
	@Test
	@Order(2)
	void aaaa() {
		System.out.println(">>>> TEST STARTED Method 2 Get By Id <<<<");
		EmployeeModel myEmp = employeeService.getEmployeeById(1);
		System.out.println("Employee Details : " + myEmp);
		
		System.out.println("-----------------------  THANK YOU  ------------------------");
	}
	
}
