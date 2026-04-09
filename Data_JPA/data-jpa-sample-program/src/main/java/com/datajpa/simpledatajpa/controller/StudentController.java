package com.datajpa.simpledatajpa.controller;
import com.datajpa.simpledatajpa.repo.StudentRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.datajpa.simpledatajpa.entity.StudentEntity;

@Controller
public class StudentController {

	
	@GetMapping("/")
	public String showStudentForm(Model model ) {
		model.addAttribute("student", new StudentEntity());
		return "StudentForm";
	}
	
	@PostMapping("/")
	public String submitStudentForm(@ModelAttribute("student") StudentEntity studentEntity) {
		
		System.out.println(studentEntity.getSno());
		System.out.println(studentEntity.getStudentName());
		
		return "Student data submitted successfully!";
	}
	
	

}
