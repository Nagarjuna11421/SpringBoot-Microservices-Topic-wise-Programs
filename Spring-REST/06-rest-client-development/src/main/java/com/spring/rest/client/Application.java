package com.spring.rest.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.spring.rest.client.server.OrderServiceWithWebClient;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		
		SpringApplication.run(Application.class, args);
		/*	// Async call
		 * ApplicationContext context = SpringApplication.run(Application.class, args);
		 * OrderServiceWithWebClient service =
		 * context.getBean(OrderServiceWithWebClient.class);
		 * 
		 * service.getOrderAsync(10);
		 */
	}

}
