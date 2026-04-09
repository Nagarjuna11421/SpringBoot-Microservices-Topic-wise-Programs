package com.sbms.rest;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sbms.feigncleint.WelcomeApiClient;

@RestController
public class GreetRestcontroller {
	
	@Autowired
	private Environment environment;
	
	@Autowired
	private WelcomeApiClient welcomeApiClient;
	
	public GreetRestcontroller(WelcomeApiClient welcomeApiClient) {
		this.welcomeApiClient= welcomeApiClient;
	}
	 	
	@GetMapping("/greet")
	public String greetMsg() {
		
	String welcomeMsgResp = welcomeApiClient.invokeWelcomeMsg();
	
	
	String portNo = environment.getProperty("server.port");
		
		return "Good morning ! ("+portNo+").\t"+welcomeMsgResp;
	}

}
