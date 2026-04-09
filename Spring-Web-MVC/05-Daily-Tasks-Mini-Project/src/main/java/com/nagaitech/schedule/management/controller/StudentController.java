package com.nagaitech.schedule.management.controller;

import java.security.NoSuchAlgorithmException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.nagaitech.schedule.management.service.StudentService;
import com.nagaitech.schedule.management.vo.LoginVo;
import com.nagaitech.schedule.management.vo.StudentVo;


@Controller
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/")
	public ModelAndView loadHomePage() {
		
		ModelAndView modelAndView = new ModelAndView();
		
	//	modelAndView.addObject("student", "");
		
		modelAndView.setViewName("homepage");
		return modelAndView;
		
	}
	@GetMapping("/home")
	public ModelAndView loadHomePageAgain() {
		
		ModelAndView modelAndView = new ModelAndView();
		
		//modelAndView.addObject("student", student);
		
		modelAndView.setViewName("homepage");
		return modelAndView;
		
	}
	
	@GetMapping("/login")
	public String toLogin(Model model) {

	    model.addAttribute("login", new LoginVo());

	    return "login";
	}
	
	@GetMapping("/register")
	public String loadRegisterForm(@ModelAttribute("student") StudentVo student) {
		
	//	model.addAttribute("student",new StudentVo());
		return "register";
	}
	
	@PostMapping("/submit-form") 
    public String handleRegisterButton(@ModelAttribute("student") StudentVo student) throws NoSuchAlgorithmException {
        
		ModelAndView  mav = new ModelAndView();
        // Logic to save student goes here
        System.out.println(student);
        
        studentService.saveStudent(student);
        mav.addObject("msg", "Form submitted successfully!");
        // Redirect to prevent "Method Not Allowed" or "Duplicate Submission" on refresh
        return "/register"; 
    }

}
