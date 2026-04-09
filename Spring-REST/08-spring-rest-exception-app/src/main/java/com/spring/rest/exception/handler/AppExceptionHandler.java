package com.spring.rest.exception.handler;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.spring.rest.exception.TicketExceptionInfo;

@RestControllerAdvice
public class AppExceptionHandler {
	
	@ExceptionHandler(value = TicketNotFoundException.class)
	public ResponseEntity<TicketExceptionInfo> handleTicketException(TicketNotFoundException ticketException){
		
		TicketExceptionInfo exceptionInfo = new TicketExceptionInfo();
		exceptionInfo.setExceptionCode("TktErrOR00xX");
		exceptionInfo.setExceptionName(ticketException.getMessage());
		exceptionInfo.setExceptionOccured(LocalDateTime.now());
		
		
		return new ResponseEntity<TicketExceptionInfo>(exceptionInfo, HttpStatus.BAD_REQUEST);
	}

}
