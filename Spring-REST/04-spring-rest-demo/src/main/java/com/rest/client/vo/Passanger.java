package com.rest.client.vo;

import java.time.LocalDate;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data
@XmlRootElement(name = "Passanger")
public class Passanger {
	
private String firstName;
	
	private String lastName;
	
	private String from;
	
	private String to;
	
	private	LocalDate dateOfJourney;


}
