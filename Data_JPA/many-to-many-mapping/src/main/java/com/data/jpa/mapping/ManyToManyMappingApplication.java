package com.data.jpa.mapping;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

import com.data.jpa.mapping.repo.StudentRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.data.jpa.mapping.entity.Course;
import com.data.jpa.mapping.entity.Student;

@SpringBootApplication
public class ManyToManyMappingApplication {


	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(ManyToManyMappingApplication.class, args);
		
		Student s1 = new Student();
		s1.setStudentName("Nagarjuna");
		
		Student s2 = new Student();
		s2.setStudentName("Sree Ram Reddy");
		
		Student s3 = new Student();
		s3.setStudentName("Sreenivasulu");
		
		Student s4= new Student();
		s4.setStudentName("Prasanth");
		
		
		Course c1 = new Course();
		c1.setCourseName("Java Fullstack Developer");
		
		Course c2 = new Course();
		c2.setCourseName("AWS");
		
		Course c3 = new Course();
		c3.setCourseName("Web Development");
		
		Course c4 = new Course();
		c4.setCourseName("Oracle");
		
		
		// group of objs into list. 
		// List<Object> list = Arrays.asList(obj1, obj2, obj2);
		
		// convert list obj to set obj
		// Set<Object> set = new HashSet<>(list);
		
		// course --> having it's students
		c1.setStudents(new HashSet<>(Arrays.asList(s1,s2,s3)));
		c2.setStudents(new HashSet<>(Arrays.asList(s4,s1)));
		c3.setStudents(new HashSet<>(Arrays.asList(s4,s1,s2)));
		c4.setStudents(new HashSet<>(Arrays.asList(s1)));
		
		// student --> their courses
		s1.setCourses(new HashSet<>(Arrays.asList(c1,c3,c4))); // list to set conversion
		s2.setCourses(new HashSet<>(Arrays.asList(c4,c1)));
		s3.setCourses(new HashSet<>(Arrays.asList(c1,c3)));
		s4.setCourses(new HashSet<>(Arrays.asList(c2,c3,c4)));
		
		List<Student> studentList = Arrays.asList(s1,s2,s3,s4);
		
		StudentRepo studentRepo = context.getBean(StudentRepo.class);
		studentRepo.saveAll(studentList);
		
		/*
		 * List<Student> studentResp = studentRepo.findAll();
		 * studentResp.forEach(System.out::println);
		 */
	}

}
