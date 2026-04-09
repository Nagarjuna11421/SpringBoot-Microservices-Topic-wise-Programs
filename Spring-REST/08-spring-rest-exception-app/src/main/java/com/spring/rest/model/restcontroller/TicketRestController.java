package com.spring.rest.model.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.spring.rest.Application;
import com.spring.rest.exception.handler.TicketNotFoundException;
import com.spring.rest.model.Passanger;
import com.spring.rest.model.Ticket;
import com.spring.rest.service.TicketService;

@RestController
public class TicketRestController {

	@Autowired
	private TicketService service;

	@PostMapping("/book-ticket")
	public ResponseEntity<Ticket> bookTicket(@RequestBody Passanger passanger) {
		Ticket ticketResp = service.bookTicket(passanger);

		if (ticketResp != null) {
			return new ResponseEntity<Ticket>(ticketResp, HttpStatus.CREATED);
		}

		return null;
	}

	@GetMapping("/get-ticket")
	public ResponseEntity<Ticket> getTicket(@RequestParam String ticketId) {

		Ticket ticket = service.getTikcet(ticketId);

		if (ticket != null) {
			return new ResponseEntity<Ticket>(ticket, HttpStatus.OK);
		}

		throw new TicketNotFoundException("Invalid Tikcet ID");

	}

	@GetMapping("/get-ticket/{ticketNumber}")
	public ResponseEntity<Ticket> getTicketByTicketId(@PathVariable("ticketNumber") String id)
	/* throws TicketNotFoundException */ {

		Ticket ticket = service.getTicketByTicketNum(id);
		if (ticket != null) {
			return new ResponseEntity<>(ticket, HttpStatus.OK);
		}
		throw new TicketNotFoundException("Ticket Number Not Found Or Invalid ticket Number");
	}

}
