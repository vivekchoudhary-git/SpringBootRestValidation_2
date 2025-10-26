package com.vivekSpringBootRest.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "employee_120124")
@Setter
@Getter
public class Employee {

	// Method-1 to generate emp_id sequentially from 1	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "emp_id")
	private int empid;
	
	@Column(name = "emp_name")
	private String name;
	
	@Column(name = "emp_designation")
	private String designation;
	
	@Column(name = "emp_mobileno")
	private String mobileno;
	
	@Column(name = "emp_email")
	private String email;
	
	@Column(name = "emp_salary")
	private int salary;
	
}


// ========================== Notes ==============================================

//  Method-2 to generate emp_id sequentially from 1	

//	@Id
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_id")
//	@SequenceGenerator(name = "emp_id", sequenceName = "emp_id", allocationSize = 1)
//	@Column(name = "emp_id")

