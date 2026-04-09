package com.spring.rest.model;

import lombok.Data;

@Data
public class Ticket {
	
	private String ticketNo;
	private String tikcketHolderName;
	private String from;
	private String to;
	private String dateOfJourney;
	private Double ticketCost;
	private String busName;

}
