package com.rest.client.vo;

import java.time.LocalDate;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data
@XmlRootElement(name = "Ticket")
public class Ticket {
	
	private Integer ticketNo;
	private String from;
	private String	to;
	private String status;
	private String ticketPrice;
	private LocalDate doj;
	

}
