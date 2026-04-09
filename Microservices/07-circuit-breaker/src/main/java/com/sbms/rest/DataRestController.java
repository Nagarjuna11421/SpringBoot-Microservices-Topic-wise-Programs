package com.sbms.rest;

import com.sbms.porperties.AppProperties;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DataRestController {

	@Autowired
	private AppProperties appProperties;

	@GetMapping("/data")
	@CircuitBreaker(fallbackMethod = "getDataFromDB", name = "nagarjuna")
	public String getDataFromRedis() {
		System.out.println("Data comes from Redis");
		int a = 10 / 0;
		return "Data comes from Redis";

	}

	public String getDataFromDB(Throwable t) {
		System.out.println("Data comes from DB");

		return "Data comes from DB";
	}

	@GetMapping("/order-msg")
	public String getMessage() {
		// Use getMessage() to match the renamed field
		Map<String, String> msgMap = appProperties.getMessages();
		return msgMap.get("order"); // Returns: "Order Message"
	}

	@GetMapping("/person")
	public String getPerson() {
		return appProperties.getMessages().get("person"); // Returns: "Nagarjuna The King"
	}

	@GetMapping("/text")
	public String getText() {
		String text = appProperties.getMessages().get("text");
		
		return  text; // Returns: "text message"
	}
}
