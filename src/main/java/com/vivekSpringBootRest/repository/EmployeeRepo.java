package com.vivekSpringBootRest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vivekSpringBootRest.model.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

	
}
