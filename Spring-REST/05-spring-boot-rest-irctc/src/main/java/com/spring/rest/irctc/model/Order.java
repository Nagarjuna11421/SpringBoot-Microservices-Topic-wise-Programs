package com.spring.rest.irctc.model;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@XmlRootElement
@NoArgsConstructor
public class Order {
	
	private Integer orderId;
	private String orderName;
	private String orderDate;

}
