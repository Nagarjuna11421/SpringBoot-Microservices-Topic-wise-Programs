package com.spring.rest.client.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import com.spring.rest.client.model.Order;
import com.spring.rest.client.server.OrderService;

@RestController
@RequestMapping("/v1/arjun-orders")
public class OrderRestController {


	@Autowired
	private OrderService orderService;

	
	@PostMapping("/order")
	public ResponseEntity<Order> bookOrder(@RequestBody Order order) {

		Order bookOrderResp = orderService.bookOrder(order);

		return new ResponseEntity<Order>(bookOrderResp, HttpStatus.CREATED);

	}
	
	@PostMapping("/order-new")
	public ResponseEntity<Order> bookOrderUsingExchange(@RequestBody Order order){
		System.out.println("request payload: "+order);
		Order orderResp = orderService.bookOrderWithsRestTemplateExchange(order);
		System.out.println("request payload: "+orderResp);
		return new ResponseEntity<Order>(orderResp, HttpStatus.CREATED);
	}
	
	@GetMapping("/order")
	public ResponseEntity<Order> getOrder(@RequestParam Integer id){
		ResponseEntity<Order> order = orderService.getOrder(id);
		
		if(order!=null) {
			return order;
		}
		return null;
	}
	
	@GetMapping("/order/{orderId}")
	public ResponseEntity<Order> getOrderById(@PathVariable Integer orderId){
		
		ResponseEntity<Order> orderResp = orderService.getOrderById(orderId);
		
		if(orderResp!=null) {
			return orderResp;
		}
		return null;
	}

}
