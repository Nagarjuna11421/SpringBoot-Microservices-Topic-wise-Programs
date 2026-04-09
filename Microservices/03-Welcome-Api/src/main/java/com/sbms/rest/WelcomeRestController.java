package com.sbms.rest;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {
	
	@Autowired
	private Environment environment;
	
	public WelcomeRestController(Environment environment) {
		this.environment=environment;
	}
	
	@GetMapping("/welcome")
	public String welcomeMessage() {
		
		String portNo = environment.getProperty("server.port");
		
		return " Welcome to Microservices Archtecture"+" ("+portNo+").";
	}

}
