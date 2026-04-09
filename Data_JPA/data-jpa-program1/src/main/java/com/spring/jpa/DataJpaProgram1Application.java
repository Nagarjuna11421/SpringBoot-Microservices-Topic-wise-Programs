package com.spring.jpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.spring.jpa.entity.StudentEntity;
import com.spring.jpa.repo.StudentRepo;

@SpringBootApplication
public class DataJpaProgram1Application {

    private final StudentRepo studentRepo;


    DataJpaProgram1Application(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }
	
	
	
	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(DataJpaProgram1Application.class, args);
		
		StudentEntity studentEntity = new StudentEntity();
//		studentEntity.setStudentName("Prasanth Neel");
//		studentEntity.setGender("Male");
//		studentEntity.setMarks(600);
//		
		StudentRepo repo = context.getBean(StudentRepo.class);
	//	StudentEntity savedEntity = 
		repo.save(studentEntity);
		
//	System.out.println("student data");
//	System.out.println("The student Id : "+savedEntity.getSno());
//	System.out.println("Student Name : "+savedEntity.getStudentName());
//	System.out.println("Gender : "+savedEntity.getGender());
//	System.out.println("Marks : "+savedEntity.getMarks());
	}

}
