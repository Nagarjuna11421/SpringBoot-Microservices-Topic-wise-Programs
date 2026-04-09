package com.spring.rest.client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfigurer {
	
	@Bean
	public RestTemplate configRestTemlate() {
		
		return new RestTemplate();
	}

}
