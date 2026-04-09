package com.sbms;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.sbms.constants.KafkaConsumerConstants;
import com.sbms.model.Order;

@Component
public class KafkaConsumerListener {
	
	@KafkaListener(topics = KafkaConsumerConstants.TOPIC, groupId = "group_nagarjuna_order")
	public void subscribeMessage(String order) {
		System.out.print("##### Message recieved from KAFKA #####");
		System.out.println(order);
		// logic to subscribe message
	}

}
