package com.security.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.stereotype.Service;

import com.security.model.EmployeeModel;
import com.security.repository.EmployeeRepository;

import jakarta.transaction.Transactional;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	
	
	public List<EmployeeModel> getAllEmployees() {
		List<EmployeeModel> allData = employeeRepository.findAll();
		return allData;
	}
	
	@Transactional
	public EmployeeModel getEmpById(Integer id) {
		
		EmployeeModel e1 = employeeRepository.findById(id).orElseThrow();
		
		EmployeeModel e2 = employeeRepository.findById(id).orElseThrow();
		
		System.out.println(e1 == e2);
		
		e1.setName("Sagarika");
		return e1;
	}
	
	public EmployeeModel getEmployeeById(Integer id) {
		
		EmployeeModel e1 = employeeRepository.findById(id).orElseThrow();
		return e1;
	}
	
	
	public EmployeeModel updateEmployee(Integer id, EmployeeModel newEmployeeDetails) throws NotFoundException {
		
		EmployeeModel oldEmployeeDetails = employeeRepository.findById(id).orElseThrow(()-> new NotFoundException() );
	
		oldEmployeeDetails.setName(newEmployeeDetails.getName());
		oldEmployeeDetails.setDateOfBirth(newEmployeeDetails.getDateOfBirth());
		oldEmployeeDetails.setEmail(newEmployeeDetails.getEmail());
		oldEmployeeDetails.setGender(newEmployeeDetails.getEmail());
		
		employeeRepository.save(oldEmployeeDetails);
		return oldEmployeeDetails;
	}
	
	
	public String deleteEmployeeById(Integer id) throws NotFoundException {
		
		employeeRepository.findById(id).orElseThrow(()-> new NotFoundException());
		employeeRepository.deleteById(id);
		
		return "Employee deleted !";
	}
	
	
	
	
	
	
}
