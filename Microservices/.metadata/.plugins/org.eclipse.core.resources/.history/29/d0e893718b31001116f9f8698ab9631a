package com.sbms.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class OrderRestController {
	
	@GetMapping("/order")
	@CircuitBreaker(fallbackMethod = "getOrderFromDatabase", name = "nagarjuna")
	public String getOrderFromRedis() {
		System.out.println("Data is grtting from Redis");
		int num = 10/0;
		return "data is getting from Redis Cache";
	}
	
	public String getOrderFromDatabase(Throwable t) {
		System.out.println("Data is grtting from DB");
		return "Data is getting from Database";
	}

}
