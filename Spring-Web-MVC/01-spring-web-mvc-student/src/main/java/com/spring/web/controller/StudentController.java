package com.spring.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.spring.web.entity.Student;
import com.spring.web.service.StudentService;

@Controller
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/")
	public String loadForm() {
					
		return "admission";
	}
	
	@PostMapping("/enrole")
	public String handleStudentFormSumbit(Student student, Model model) {
		
		model.addAttribute("message", "Student enrolement done successfully.");
		
		studentService.enroleStudent(student);
		System.out.println(student);
		
		return "admission";
	}

}
