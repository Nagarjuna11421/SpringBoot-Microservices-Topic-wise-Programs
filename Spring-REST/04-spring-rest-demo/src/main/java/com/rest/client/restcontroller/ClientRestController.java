package com.rest.client.restcontroller;

import java.net.ResponseCache;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rest.client.service.ClientService;
import com.rest.client.vo.Passanger;
import com.rest.client.vo.Ticket;

@RestController
@RequestMapping("/v1/arjun-travels")
public class ClientRestController {
	
	@Autowired
	private ClientService clientService;
	
	@PostMapping("/book-ticket")
	public ResponseEntity<Ticket> bookTrainTicket(@RequestBody Passanger passanger) {
		Ticket bookTrainTicket = clientService.bookTrainTicket(passanger);

			return new ResponseEntity<Ticket>(bookTrainTicket, HttpStatus.CREATED);
	}
	
	@GetMapping("/get-ticket-info/{ticketNo}")
	public ResponseEntity<Ticket> getTicketInfo(@PathVariable(name = "ticketNo") Integer ticketNo){
		
		Ticket ticektInfo = clientService.getTicektInfo(ticketNo);
		return new ResponseEntity<Ticket>(ticektInfo, HttpStatus.OK);
	}
	
	@GetMapping("/get-ticket-info")
	public ResponseEntity<Ticket> getTicketData(@RequestParam(name = "ticketNo") Integer ticketNo){
		
		Ticket ticektInfo = clientService.getTicektInfo(ticketNo);
		return new ResponseEntity<Ticket>(ticektInfo, HttpStatus.OK);
	}
	
	// book a ticket in xml format 
	@PostMapping("/book")
	public ResponseEntity<Ticket> bookTicket(@RequestBody Passanger passanger){
		
		Ticket bookTicket = clientService.bookTicket(passanger);
		
		return new ResponseEntity<>(bookTicket, HttpStatus.CREATED);
	}
	

}
