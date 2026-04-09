package com.sbms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.sbms.constants.KafkaProducerConstants;
import com.sbms.model.Order;

@Service
public class OrderService {
	
	@Autowired
	private KafkaTemplate<String, Order> kafkatemplate;
	
	public String addMessage(Order order) {
		
		// publish  message to Kafka
		kafkatemplate.send(KafkaProducerConstants.TOPIC, order);
		
		return "Message published to Kafka Topic";
	}

}
