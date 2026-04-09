package com.spring.rest.client.server;

import org.springframework.http.MediaType;
import java.util.Collections;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriBuilder;
import org.springframework.web.util.UriComponentsBuilder;
import com.spring.rest.client.config.AppConfigurer;
import com.spring.rest.client.model.Order;

@Service
public class OrderService {

    private final AppConfigurer appConfigurer;

	private static final String SERVER_APP_ORDER_BOOKING_URL = "http://localhost:8080/order";
	private static final String SERVER_APP_ORDER_GETTING_URL = "http://localhost:8080/get-order";
	private static final String SERVER_APP_ORDER_GETTING_URL_BY_PATHVARIABLE = "http://localhost:8080/get-order/{orderId}";

    OrderService(AppConfigurer appConfigurer) {
        this.appConfigurer = appConfigurer;
    }

	public Order bookOrder(Order order) {

		RestTemplate restTemplate = new RestTemplate();
		// postForEntity(url, RequestObject, ResponseInwhichClass)
		ResponseEntity<Order> postForEntity = restTemplate.postForEntity(SERVER_APP_ORDER_BOOKING_URL, order,
				Order.class);

		Order orderResp = postForEntity.getBody();

		return orderResp;
	}

	public Order bookOrderWithsRestTemplateExchange(Order order) {

		RestTemplate restTemplate = new RestTemplate();

		// prepare Http Headers
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

		// prepare Http entity request obj& Must wrap payload and headers
		HttpEntity<Order> entity = new HttpEntity<>(order, headers);

		// call exchange method
		ResponseEntity<Order> responseEntity = restTemplate.exchange(SERVER_APP_ORDER_BOOKING_URL, HttpMethod.POST,
				entity, Order.class);

		HttpStatusCode statusCode = responseEntity.getStatusCode();
		if (statusCode.is2xxSuccessful()) {
			return responseEntity.getBody();
		}

		return null;
	}

	public ResponseEntity<Order> getOrder(Integer id) {

		RestTemplate restTemplate = new RestTemplate();

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

		HttpEntity<Order> entity = new HttpEntity<>(headers);

		UriComponentsBuilder builder =
				UriComponentsBuilder.fromUriString(SERVER_APP_ORDER_GETTING_URL)
				.queryParam("id",id);
		
		final String URL = builder.toUriString();

		ResponseEntity<Order> responseEntity = restTemplate.exchange(URL, HttpMethod.GET, entity,
				Order.class);

		return responseEntity;
	}
	
	public ResponseEntity<Order> getOrderById(Integer orderId){
		RestTemplate restTemplate = new RestTemplate();
		
		//prepare headers
		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		
		// prepare entity req
		HttpEntity<Order> entity = new HttpEntity<>(headers);
		
		ResponseEntity<Order> responseEntity =
				restTemplate.exchange(SERVER_APP_ORDER_GETTING_URL+"/{orderId}", HttpMethod.GET, entity, Order.class, orderId);
		
		
		return responseEntity;
		
	}

}