package com.sbms.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.sbms.entity.Employee;

@Repository
public interface EmployeeRepo extends CrudRepository<Employee, Integer> {
	
	

	
	
}
