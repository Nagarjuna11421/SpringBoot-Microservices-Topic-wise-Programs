package com.rest.client.exception;

import org.springframework.stereotype.Component;

@Component
public class InvalidTicketException extends Exception{
	
	public InvalidTicketException() {
		
	}
	
	public InvalidTicketException(String exceptionMessage) {
		super(exceptionMessage);
	}

}
