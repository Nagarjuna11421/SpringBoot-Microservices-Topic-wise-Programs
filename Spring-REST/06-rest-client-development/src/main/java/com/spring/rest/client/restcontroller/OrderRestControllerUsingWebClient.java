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
import com.spring.rest.client.server.OrderServiceWithWebClient;

@RestController
@RequestMapping("/wc/order")
public class OrderRestControllerUsingWebClient {

 	// Third party API integration using WebClient
	
	@Autowired
	private OrderServiceWithWebClient orderService;

  
	@PostMapping("/save")
	public ResponseEntity<Order> saveOrder(@RequestBody Order order) throws Exception{
		System.out.println(order);
		Order orderResp = orderService.saveOrder(order);
		System.out.println(orderResp);
		return new ResponseEntity<Order>(orderResp, HttpStatus.CREATED);
	}
	
	@GetMapping("/get/{orderId}")
	public ResponseEntity<Order> getOrderByOrderId(@PathVariable Integer orderId){
		
		Order orderResp = orderService.getOrderById(orderId);
		
		return new ResponseEntity<Order>(orderResp,HttpStatus.OK);
	}
	
	@GetMapping("/get")
	public ResponseEntity<Order> getOrder(@RequestParam("id") Integer orderId){
		
		Order orderResp = orderService.getOrderById(orderId);
		
		return new ResponseEntity<Order>(orderResp,HttpStatus.OK);
	}
	
	
//	@GetMapping("/get-order")
//	public ResponseEntity<Order> getOrderAsyncCall(@RequestParam("id") Integer orderId){
//		
//		 orderService.getOrderAsync(orderId);
//		
//		return new ResponseEntity<Order>(,HttpStatus.OK);
//	}

}
