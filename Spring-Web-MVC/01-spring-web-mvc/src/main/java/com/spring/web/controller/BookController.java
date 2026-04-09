package com.spring.web.controller;

import com.spring.web.Application;

import jakarta.websocket.server.PathParam;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class BookController {

	private final Application application;

	BookController(Application application) {
		this.application = application;
	}

	@GetMapping("/author")
	public ModelAndView getName(@RequestParam(value = "author") String name) {

		ModelAndView mav = new ModelAndView();
		String wish = "Hello <span style=\"font-size:40px; color=white\">"+name+"</span>, Good morning";
		mav.addObject("mes", wish);
		mav.setViewName("index");
		return mav;
	}

	@GetMapping("/book-only")
	public ModelAndView getBook(@RequestParam String name) {

		ModelAndView modelAndView = new ModelAndView();
		modelAndView.addObject("message", name);
		modelAndView.setViewName("index");
		return modelAndView;
	}

	@GetMapping("/book")
	public ModelAndView getBookByAuthor(@RequestParam String bk, @RequestParam String name) {
		
		ModelAndView modelAndView = new ModelAndView();
		String name1 = bk+" :: "+name;
		modelAndView.addObject("msg",name1);
		modelAndView.setViewName("index");
		return modelAndView;
	}
	@GetMapping("/car/{carId}")
	public ModelAndView getCar(@PathVariable  Integer carId) {
		ModelAndView mav = new ModelAndView();
		String color="";
		if(carId>=10) {
			color="Blue";
		}else {
			color= "Black";
		}
		
		mav.addObject("message", "The Car Color is :: "+color);
		mav.setViewName("index");
		return mav;
	}
	
	@GetMapping("/car/{carId}/location/{city}")
	public ModelAndView getCarByLoc(@PathVariable  Integer carId, @PathVariable String city) {
		ModelAndView mav = new ModelAndView();
		String color="";
		if(carId>=10) {
			color="Blue";
		}else {
			color= "Black";
		}
		
		mav.addObject("message", "The Car Color is :: "+color+"<br>This car is impoted from "+city);
		mav.setViewName("index");
		return mav;
	}
	
	@GetMapping("/wish/{name}")
	public String getName(@PathVariable String name, Model model) {
		model.addAttribute("message", "Good Morning "+name);
		return "index";
	}
}
