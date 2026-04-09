package com.rest.client.service;

import org.springframework.http.MediaType;
import java.util.Collections;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestTemplate;

import com.rest.client.vo.Passanger;
import com.rest.client.vo.Ticket;

@Service
public class ClientService {

	@Autowired
	private RestTemplate restTemplate;

	private static final String PROVIDER_TICKET_BOOKING_URL = "http://localhost:8080/book-ticket";
	private static final String PROVIDER_TICKET_GETTING_URL = "HTTP://LOCALHOST:8080/get-ticket/{ticketNo}";
	private static final String PROVIDER_TICKET_GETTING_URL2 = "HTTP://LOCALHOST:8080/get-ticket?ticketNo={ticketNo}";

//	URL url2 = new URL(url, PROVIDER_TICKET_BOOKING_URL);

	public Ticket bookTrainTicket(Passanger passanger) {

		RestTemplate restTemplate = new RestTemplate();
		// restTemplate.exchange(new URL(PROVIDER_TICKET_BOOKING_URL), HttpMethod.POST,
		// passanger, Ticket.class);

		ResponseEntity<Ticket> ticketResp = restTemplate.postForEntity(PROVIDER_TICKET_BOOKING_URL, passanger,
				Ticket.class);

		Ticket ticket = ticketResp.getBody();
		// boolean is2xxSuccessful = statusCode.is2xxSuccessful();
		if (ticket != null) {
			System.out.println(ticketResp);
			return ticket;
		}

		throw new RuntimeException("Couldn't process now, Please try again later");

	}

	public Ticket getTicektInfo(Integer ticketNo) {

		ResponseEntity<Ticket> responseEntity = restTemplate.getForEntity(PROVIDER_TICKET_GETTING_URL, Ticket.class,
				ticketNo);
		@Nullable
		Ticket ticket = responseEntity.getBody();
		HttpStatusCode statusCode = responseEntity.getStatusCode();
		if (statusCode.is2xxSuccessful()) {
			return ticket;
		}
		throw new RuntimeException("Invalid Ticket number entered, please check and try again");
	}

	public Ticket bookTicket(Passanger passanger) {

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON); // 
		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
		//Ticket ticket = new Ticket();
		HttpEntity entity = new HttpEntity<>(passanger, headers);
		
		ResponseEntity<Ticket> responseEntity =
				restTemplate.exchange(PROVIDER_TICKET_BOOKING_URL, HttpMethod.POST,	entity, Ticket.class);

		HttpStatusCode statusCode = responseEntity.getStatusCode();
		if (statusCode.is2xxSuccessful()) {
			Ticket ticketResp = responseEntity.getBody();
			return ticketResp;
		}

		return null;
	}

}
