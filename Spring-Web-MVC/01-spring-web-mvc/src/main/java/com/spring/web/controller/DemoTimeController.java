package com.spring.web.controller;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
//@RequestMapping("api/v1")
public class DemoTimeController {
	
	@GetMapping("/date")
	public ModelAndView getTime() {
		
		ModelAndView modelAndView = new ModelAndView();
		
		 LocalDateTime now = LocalDateTime.now();
		String msg = "Today Date & Time :: "+now;
		String substring = msg.substring(0,msg.length()-10);
		
		modelAndView.addObject("msg", substring);
		
		modelAndView.setViewName("index");
		return modelAndView;
	}
	
	@GetMapping("/name")
	public ModelAndView getMyName() {
		
		ModelAndView mav= new ModelAndView();
		String name ="Nagarjuna";
		
		mav.addObject("name",name);
		mav.setViewName("name");
		
		return mav;
		
	}

}
