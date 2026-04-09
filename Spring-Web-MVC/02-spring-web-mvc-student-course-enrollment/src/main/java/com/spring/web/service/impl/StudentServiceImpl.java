package com.spring.web.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.spring.web.Application;
import com.spring.web.binding.Student;
import com.spring.web.controller.StudentController;
import com.spring.web.entity.StudentEntity;
import com.spring.web.repo.StudentRepo;
import com.spring.web.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{

   
	
	@Autowired
	private StudentRepo studentRepo;

	@Override
	public void enroleStudent(Student student) {
		StudentEntity studentEntity = new StudentEntity();
		BeanUtils.copyProperties(student, studentEntity);
		
		studentEntity.setTimings(Arrays.toString(student.getTimings()));
		
		studentRepo.save(studentEntity);
	}

//	@Override
//	public List<Student> getEnrolledStudentData() {
//		List<StudentEntity> allStudentList = studentRepo.findAll();
//		List<Student> studentList = new ArrayList<>();
//		//BeanUtils.copyProperties(allStudentList, studentList);
//		for (StudentEntity studentEntity : allStudentList) {
//			for(Student student:studentList)
//				BeanUtils.copyProperties(allStudentList, studentList);
//		}
//		
//		
//		
//		return null;
//	}

}
