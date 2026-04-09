package com.spring.rest.demo.restcontroller;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.rest.demo.vo.ConsumerVo;

@RestController
public class ConsumerRestcontroller {
	
	@GetMapping("/welcome")
	public String getWelcomeMsg() {
		
		return "Welcome to Sprig REST APIS";
	}
	
	@GetMapping("/greet")
	public ResponseEntity<String> getGreetMsg(){
		
		String msg = "Hi, Good Evening Ram";
		
		ResponseEntity<String> responseEntity = new ResponseEntity<>(msg,HttpStatus.OK);
		
		return responseEntity;
	}

	
	@GetMapping("/consumer")
	public ResponseEntity<ConsumerVo> getConsumer(){
		
		ConsumerVo consumer = new ConsumerVo();
		consumer.setCId(1001);
		consumer.setCName("Aravind Mehta");
		consumer.setMnfrDate(LocalDate.now());
		
		return new ResponseEntity<>(consumer, HttpStatus.OK);
	}
	
	@PostMapping( value="/save",
				  consumes = {"application/xml", "application/json"},
				  produces = {"application/json", "application/xml"}
			)
	public ResponseEntity<ConsumerVo> saveConsumer(@RequestBody ConsumerVo consumer) {
		System.out.println(consumer);
	return new ResponseEntity<ConsumerVo>(consumer, HttpStatusCode.valueOf(400));
	}
}

