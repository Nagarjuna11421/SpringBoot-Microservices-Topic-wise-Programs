package com.spring.rest.client.server;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import com.spring.rest.client.model.Order;

import reactor.core.Disposable;

@Service
public class OrderServiceWithWebClient {

    private final OrderService orderService;

    private final RestTemplate configRestTemlate;

	// read values from .properties

	@Value("${provider.endpoint.post.order}")
	private String PROVIDER_ORDER_POST_URL;

	@Value("${provider.endpoint.get.order}")
	private String PROVIDER_ORDER_GET_URL;

    OrderServiceWithWebClient(RestTemplate configRestTemlate, OrderService orderService) {
        this.configRestTemlate = configRestTemlate;
        this.orderService = orderService;
    }
	// third party api integration using webclient

	// post request
	public Order saveOrder(Order order) throws Exception {

		WebClient webClient = WebClient.create();

		Order orderResp = webClient.post()
				.uri(PROVIDER_ORDER_POST_URL)
				.body(BodyInserters.fromValue(order))
				.header("Content-Type", "application/json")
				.accept(MediaType.APPLICATION_JSON)
				.retrieve()
				.bodyToMono(Order.class)
				.block();

		if (orderResp != null) {
			return orderResp;
		}
		return null;
	}

	
	public Order getOrderById(Integer orderId) {
		
		WebClient webClient = WebClient.create();
		
		Order order = webClient.get()
		.uri(PROVIDER_ORDER_GET_URL+"/{orderId}", orderId) // may get error here 
		.accept(MediaType.APPLICATION_JSON)
		.retrieve()
		.bodyToMono(Order.class)
		.block();
		
		if(order!=null) {
			return order;
		}
		return null;
	}
	
	public Order getOrder(Integer orderId) {
		
		WebClient webClient = WebClient.create();
	
		Order order = webClient.get()
		.uri(PROVIDER_ORDER_GET_URL, orderId)
		.accept(MediaType.APPLICATION_JSON)
		.retrieve()
		.bodyToMono(Order.class)
		.block();
		
		if(order!=null) {
			return order;
		}
		
		return null;
	}
	
	
	public void getOrderAsync(Integer orderId) {
		System.out.println("Asycn Started........");
		
		WebClient  webClient = WebClient.create();
		
		 webClient.get()
		.uri(PROVIDER_ORDER_GET_URL+"/"+ orderId)
		.accept(MediaType.APPLICATION_JSON)
		.retrieve()
		.bodyToMono(Order.class)
		.subscribe(resp -> handleOrder(resp));
		  
		 System.out.println("Asycn ended........");
	
	}
	
	public void handleOrder(Order order) {
		System.out.println(order);
	}
}
