package com.spring.rest.irctc.restcontroller;

import java.time.LocalDate; 
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring.rest.irctc.model.Passanger;
import com.spring.rest.irctc.model.Ticket;

@RestController
public class ETrainTicketRestController {

	private Map<Integer, Ticket> ticketMap = new HashMap<>();

	@PostMapping(value = "/book-ticket",
			consumes = { "application/xml", "application/json" },
			produces = { "application/json", "application/xml" }
	)
	public ResponseEntity<Ticket> bookTicket(@RequestBody Passanger passanger) {

		// logict random num generator

		Integer randomNo = new Random().nextInt(100000, 999999);

		Ticket ticket = new Ticket();
		ticket.setTicketNo(randomNo);
		ticket.setFrom(passanger.getFrom());
		ticket.setTo(passanger.getTo());
		ticket.setStatus("CONFIRMED");
		ticket.setTicketPrice("2350.00 INR");
		//passanger.setDateOfJourney(LocalDate.now());
	//	passanger.setDateOfJourney(LocalDate.of(passanger.getDateOfJourney().getYear(), passanger.getDateOfJourney().getMonthValue(), passanger.getDateOfJourney().getDayOfMonth()));
		ticket.setDoj(passanger.getDateOfJourney());

		System.out.println(ticket);

		Integer ticketNoResp = ticket.getTicketNo();
		ticketMap.put(ticketNoResp, ticket);

		return new ResponseEntity<Ticket>(ticket, HttpStatus.CREATED);
	}

	@GetMapping(value = "/get-ticket",
			produces = { "application/xml", "application/json" }
	)

	public ResponseEntity<Ticket> getBookedTicket(@RequestParam(name="ticketNo") Integer ticketNo) {

		if (ticketMap.containsKey(ticketNo)) {

			Ticket ticket = ticketMap.get(ticketNo);

			return new ResponseEntity<Ticket>(ticket, HttpStatus.OK);

		}

		throw new RuntimeException("Invalid Ticket Number. Please check ticket Numbetr and try again.");

//		return null;
	}

	@GetMapping(value = "/get-ticket/{ticketNo}", 
			produces = { "application/xml", "application/json" }
	)

	public ResponseEntity<Ticket> getTicket(@PathVariable Integer ticketNo) {

		if (ticketMap.containsKey(ticketNo)) {

			Ticket ticket = ticketMap.get(ticketNo);

			return new ResponseEntity<Ticket>(ticket, HttpStatus.OK);

		}

		throw new RuntimeException("Invalid Ticket Number. Please check ticket Numbetr and try again.");

//	return null;
	}

}
