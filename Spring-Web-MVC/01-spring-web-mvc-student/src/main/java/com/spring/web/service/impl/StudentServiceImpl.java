package com.spring.web.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.web.entity.Student;
import com.spring.web.repository.StudentRepository;
import com.spring.web.service.StudentService;

@Service
public class StudentServiceImpl  implements StudentService{
	
	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Student getStundet() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Student enroleStudent(Student student) {
		
		studentRepository.save(student);
			
		return student;
	}

}
