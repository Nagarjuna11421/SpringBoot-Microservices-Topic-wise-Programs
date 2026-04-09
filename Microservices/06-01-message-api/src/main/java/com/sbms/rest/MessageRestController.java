package com.sbms.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class MessageRestController {
	//@Autowired
	@Value("${text.message}")
	private String msg;
	
	@Value("${spring.application.name}")
	private String appName;
	
	@GetMapping("/msg")
	public String getMesaage() {
		
		return msg;
	}
	
	@GetMapping("/appname")
	public String getAppName(){
		
		return "The Application from YML file of this service is :: "+appName;
	}

}
