package com.sbms.restcontroller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class OrderRestController {

	@Value("${text.message}")
	private String msg;
	
	@GetMapping("/msg")
	public String getMessage() {
		
		return msg;
	}
}
