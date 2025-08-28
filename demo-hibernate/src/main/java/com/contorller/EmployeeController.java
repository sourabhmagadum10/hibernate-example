package com.contorller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.entity.EmployeeEntity;
import com.repositery.EmployeeRepositery;

@RequestMapping("/emp")
public class EmployeeController {
	
	public EmployeeRepositery empRepo;
	 
	@GetMapping
	public List<EmployeeEntity> allEmp(){ 
		return empRepo.findAll();
	}
	
	@PostMapping
	public EmployeeEntity allEmp(@RequestBody EmployeeEntity emp) {
		return empRepo.save(emp);
	}

	

}
