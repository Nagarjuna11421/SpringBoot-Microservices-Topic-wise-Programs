package com.rest.client.exception.handler;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.rest.client.exception.InvalidTicketException;
import com.rest.client.vo.TicketExceptionInfo;

@RestControllerAdvice
public class TicketExceptionHandler {

	@ExceptionHandler(value = InvalidTicketException.class)
	public ResponseEntity<TicketExceptionInfo> handleTicketException(InvalidTicketException invalidTicketException) {

		TicketExceptionInfo ticketExceptionInfo = new TicketExceptionInfo();
		ticketExceptionInfo.setExceptionCode("TKT404");
		ticketExceptionInfo.setExceptionMessage(invalidTicketException.getMessage());
		ticketExceptionInfo.setExceptionOccured(LocalDateTime.now());

		return new ResponseEntity<>(ticketExceptionInfo, HttpStatus.BAD_REQUEST);
	}

}
