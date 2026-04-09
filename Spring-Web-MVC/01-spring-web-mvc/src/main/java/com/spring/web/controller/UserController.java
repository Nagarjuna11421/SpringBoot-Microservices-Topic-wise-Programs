package com.spring.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.spring.web.form.binding.User;

@Controller
public class UserController {

    private final BookController bookController;

    UserController(BookController bookController) {
        this.bookController = bookController;
    }
	
	@GetMapping("/")
	public String loadForm() {
		
		return "form";
	}
	
	
	@PostMapping("/user")
	public String handleFormSubmit(User user, Model model){
		System.out.println(user);
		model.addAttribute("form", "User Saved Successfully.");
		
		return "form";
	}
}
