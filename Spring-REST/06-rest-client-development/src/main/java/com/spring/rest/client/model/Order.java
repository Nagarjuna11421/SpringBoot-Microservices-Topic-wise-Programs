package com.spring.rest.client.model;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class Order {
	private Integer orderId;
	private String orderName;
	private String orderDate;

}
