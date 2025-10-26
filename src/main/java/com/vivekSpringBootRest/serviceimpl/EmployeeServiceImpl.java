package com.vivekSpringBootRest.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vivekSpringBootRest.model.Employee;
import com.vivekSpringBootRest.repository.EmployeeRepo;
import com.vivekSpringBootRest.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepo employeeRepo;
	
	@Override
	public Employee saveEmployeeData(Employee employee) {
		
		Employee savedEmp = employeeRepo.save(employee);
		
		return savedEmp;
	}

}
