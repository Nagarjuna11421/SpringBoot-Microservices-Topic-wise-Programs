package com.spring.rest.exception;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TicketExceptionInfo {
	
	private String exceptionCode;
	private String exceptionName;
	private LocalDateTime exceptionOccured;
	

}
