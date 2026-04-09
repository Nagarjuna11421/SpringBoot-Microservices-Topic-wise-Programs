package com.sbms.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import com.sbms.constants.KafkaProducerConstants;
import com.sbms.model.Order;


@Configuration
public class KafkaProducerConfigurer {
	
	
	@SuppressWarnings("removal")
	@Bean
	public ProducerFactory<String, Order> producerFactory(){
		
		Map<String, Object> producerConfigProperties = new HashMap<>();
		
		producerConfigProperties.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, KafkaProducerConstants.HOST);
		producerConfigProperties.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
		producerConfigProperties.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
		
		return new DefaultKafkaProducerFactory<>(producerConfigProperties);
	}
	
	
	@Bean
	public KafkaTemplate<String, Order> kafkaTemplate(){
		return new KafkaTemplate<>(producerFactory());
	}
	
	
}
