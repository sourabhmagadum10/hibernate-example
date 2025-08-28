package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class EmployeeEntity {
	@Id
	@GeneratedValue
	@Column(name="EId")
	private Long Id;	
	
	@Column(name= "name", nullable= false)
	private String eName;
	
	@Column 
	private Double salary;
	
	@Column(name="Job")
	private String place;
	
	
}
