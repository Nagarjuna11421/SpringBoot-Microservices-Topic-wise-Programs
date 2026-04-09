package com.spring.rest.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.spring.rest.model.Passanger;
import com.spring.rest.model.Ticket;

@Service
public class TicketService {
	
	private Map<String,Ticket> map = new HashMap<>();
	
	int id=1;
	String ticketId ="";
	
	public Ticket bookTicket(Passanger passanger) {
		String ticketPrefix ="TKT";
		String format =String.format("%04d", id);
	    ticketId = ticketPrefix+format;
	    
	    Ticket ticket = new Ticket();
	    ticket.setTikcketHolderName(passanger.getPassangerName());
	    ticket.setTicketNo(ticketId);
	    ticket.setFrom(passanger.getFrom());
	    ticket.setTo(passanger.getTo());
	    ticket.setBusName(passanger.getBusName());
	    ticket.setDateOfJourney(passanger.getDateOfJourney());
	    ticket.setTicketCost(passanger.getTicketPrice());
	    
		map.put(ticketId, ticket);
		//id sequence
		id =id+1;
		System.out.println(ticket);
		return ticket;
	}
	
	public Ticket getTikcet(String ticketNum) {
		
		if(map.containsKey(ticketNum)) {
			Ticket ticket = map.get(ticketNum);
			System.out.println(ticket);
			return ticket;
		}
		return null;
	}
	
	public Ticket getTicketByTicketNum(String ticketNum) {
		
		if(map.containsKey(ticketNum)) {
			Ticket ticket = map.get(ticketNum);
			System.out.println(ticket);
			return ticket;
		}
		return null;
	}

}
