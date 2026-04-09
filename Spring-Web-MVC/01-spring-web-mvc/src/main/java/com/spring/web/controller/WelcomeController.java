package com.spring.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
//@RequestMapping("api/v1")
public class WelcomeController {
	
	@GetMapping("/welcome")
	public ModelAndView getWelcomeMsg() {
		
		ModelAndView mav = new ModelAndView();
		
		mav.addObject("message", "Welcome to Spring-Web-MVC Session."
				+ "<br>Now you are ready to learn <span>Spring Web MVC</span> Topic.");
		
		mav.setViewName("index");
		return mav;
	}
	
	
	@GetMapping("/greet")
	public ModelAndView getGreetMsg() {
		
		ModelAndView modelAndView = new ModelAndView();
		
		modelAndView.addObject("greet_message", "Hello Students, Good morning everyone.");
		
		modelAndView.setViewName("index");
		return modelAndView;
	}

}
