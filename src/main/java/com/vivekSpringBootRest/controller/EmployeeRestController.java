package com.vivekSpringBootRest.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vivekSpringBootRest.exception.CustomException;
import com.vivekSpringBootRest.model.Employee;
import com.vivekSpringBootRest.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeRestController {

	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/saveEmp")
	public ResponseEntity<Object> insertEmployeeDetails(@RequestBody Employee employee) {
		
		// here first we are validating the employee data before doing any operation
//		validateEmployee(employee);
		
		// prefer this validation 
		validateEmployeeMethod2(employee);
		
		Employee savedEmp = employeeService.saveEmployeeData(employee);
		
		return new ResponseEntity<>(savedEmp, HttpStatus.CREATED);
		
	}
	
	// here we are doing validation of Employee object suggested by becoder youtube and chatGPT
	private void validateEmployee(Employee employee) throws IllegalArgumentException {
		
		if(employee.getName()== null) {
			
			throw new IllegalArgumentException("employee name can not be null");
		}
		
		if(employee.getName() != null && employee.getName().isEmpty()) {
			
			throw new IllegalArgumentException("employee name can not be empty");
		}
		
		if(employee.getDesignation() == null) {
			
			throw new IllegalArgumentException("employee designation can not be null");
		}
		
		if(employee.getDesignation() !=null && employee.getDesignation().isEmpty()) {
			
			throw new IllegalArgumentException("employee designation can not be empty");
		}
		
		if(employee.getMobileno().length() < 10) {
			
			throw new IllegalArgumentException("mobile no must have 10 digit");
		}
		
		// copied from chatGPT
		 if (employee.getEmail() == null || !employee.getEmail().matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
	            throw new IllegalArgumentException("Invalid email format");
	        }
		
		 if(employee.getSalary() <= 0) {
			 
		 throw new IllegalArgumentException("salary amount must be greater than zero");
					
		 }
		 	 
	}
	
	// this is another way to do validation (Better Way) suggested by chatGPT
	// Here we can show multiple exceptions in one time
	private void validateEmployeeMethod2(Employee employee) {
		
		Map<String, String> errorMap = new LinkedHashMap<>();
		
		if(employee.getName()== null) {
			
			errorMap.put("name", "name must not be null");
		}
		
		if(employee.getName() != null && employee.getName().isEmpty()) {
			
			errorMap.put("name", "name must not be empty");
		}
		
		if(employee.getDesignation() == null) {
			
			errorMap.put("designation", "designation must not be null");
		}
		
		if(employee.getDesignation() !=null && employee.getDesignation().isEmpty()) {
			
			errorMap.put("designation", "designation must not be empty");
		}
		
		if(employee.getMobileno().length() < 10) {
			
			errorMap.put("mobileno", "mobile no must have 10 digits");
		}
		
		// copied from chatGPT
		 if (employee.getEmail() == null || !employee.getEmail().matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
	            
			 errorMap.put("email", "invalid email address");
	        }
		
		 if(employee.getSalary() <= 0) {
			 
			 errorMap.put("salary", "salary amount can not be zero");
					
		 }
		 	 
		if(!errorMap.isEmpty()) {
			
		throw new CustomException("Employee Validation is Failed ", errorMap);
		}
		
	}
	
}
