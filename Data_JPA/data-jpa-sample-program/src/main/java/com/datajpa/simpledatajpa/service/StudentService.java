package com.datajpa.simpledatajpa.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.datajpa.simpledatajpa.entity.StudentEntity;
import com.datajpa.simpledatajpa.repo.StudentRepo;

@Service
public class StudentService {
	@Autowired
	//private StudentEntity studentEntity;
	
	

	private StudentRepo studentRepo;
	
	public StudentService(StudentRepo studentRepo) {
		this.studentRepo=studentRepo;
	}
	
	public StudentService() {
		
	}
	
	public StudentEntity sumbitStudentData() {
	//	StudentEntity savedEntity = studentRepo.save(studentEntity);
		return null;// savedEntity;
	}

}
