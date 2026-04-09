package com.spring.rest.irctc.restcontroller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring.rest.irctc.model.Order;

@RestController
public class OrderRestController {
	
	private Map<Integer, Order> map= new HashMap<>();
	int id=0;
	
	@PostMapping(value = "/order",
			consumes = {"application/json","application/xml"},
			produces = {"application/json","application/xml"})
	public ResponseEntity<Order> bookOrder(@RequestBody Order order){
		order.setOrderId(id);
		map.put(id, order);
		id =id+1;
		
		System.out.println(order);
		return new ResponseEntity<Order>(order, HttpStatus.CREATED);
	}
	
	@GetMapping(value = "/get-order/{orderId}",
			produces = {"application/json","application/xml"})
	public ResponseEntity<Order> getOrderById(@PathVariable Integer orderId){
		
		if(map.containsKey(orderId)){
			Order order = map.get(orderId);
		System.out.println(order);
		return new ResponseEntity<Order>(order, HttpStatus.CREATED);
		}
		
		return null;
	}
	
	@GetMapping(value = "/get-order",
			produces = {"application/json","application/xml"})
	public ResponseEntity<Order> getOrder(@RequestParam Integer id){
		if(map.containsKey(id)){
			Order order = map.get(id);
		System.out.println(order);
		return new ResponseEntity<Order>(order, HttpStatus.CREATED);
		}
		
		return null;
	}
}
