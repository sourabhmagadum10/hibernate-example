package com.service;

import java.util.List;

import com.entity.EmployeeEntity;
import com.repositery.EmployeeRepositery;

public class EmployeeService {

	private EmployeeRepositery emprepo;
	
	public List<EmployeeEntity> allList(){
		return emprepo.findAll();
	}
	
	public void save(EmployeeEntity emp) {
		emprepo.save(emp);
	}
	
	public void deleteEmp(Long id) {
		emprepo.deleteById(id);
	}
	
	public EmployeeEntity getEmp(Long id) {
		return emprepo.getById(id);
	}
}
