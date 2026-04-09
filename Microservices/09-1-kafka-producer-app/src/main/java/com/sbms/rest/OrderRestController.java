package com.sbms.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sbms.model.Order;
import com.sbms.service.OrderService;

@RestController
public class OrderRestController {

	@Autowired
	private OrderService orderService;

	
	@PostMapping("/order")
	public String createOrder(@RequestBody Order order) {

		String message = orderService.addMessage(order);

		return message+" :: \n"+order;
	}

}
