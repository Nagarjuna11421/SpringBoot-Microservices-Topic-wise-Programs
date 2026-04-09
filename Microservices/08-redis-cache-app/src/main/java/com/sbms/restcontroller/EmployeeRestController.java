package com.sbms.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sbms.entity.Employee;
import com.sbms.repository.EmployeeRepo;

@RestController
public class EmployeeRestController {
	
	@Autowired
	private EmployeeRepo repo;
	
	@PostMapping("/employee")
	public String saveEmp(@RequestBody Employee emp) {
		System.out.println(emp);
		repo.save(emp);
		
		return "Employee saved.";
	}
	
	@GetMapping("/employees")
	public Iterable<Employee> getEmps(){
		System.out.println(repo.findAll());
		return repo.findAll();
	}

}
