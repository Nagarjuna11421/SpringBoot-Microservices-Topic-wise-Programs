package com.spring.rest.model;

import lombok.Data;

@Data
public class Passanger {
	
	private String passangerName;
	
	private String from;
	
	private String to;
	
	private String dateOfJourney;
	
	private Double ticketPrice;
	
	private String busName;

}
