package com.rest.client.vo;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TicketExceptionInfo {
	
	private String exceptionCode;
	private String exceptionMessage;
	private LocalDateTime exceptionOccured;

}
