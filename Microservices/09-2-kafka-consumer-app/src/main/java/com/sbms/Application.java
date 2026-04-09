package com.sbms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

import com.sbms.constants.KafkaConsumerConstants;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	
	/*
	 * @KafkaListener(topics = KafkaConsumerConstants.TOPIC, groupId =
	 * "group_nagarjuna_order") public void subscribeMessage(String order) {
	 * System.out.print("##### Message recieved from KAFKA #####");
	 * System.out.println(order); // logic to subscribe message }
	 */
}
