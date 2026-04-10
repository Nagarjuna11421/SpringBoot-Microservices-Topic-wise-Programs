package com.spring.rest.irctc.restcontroller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.spring.rest.irctc.model.Passanger;
import com.spring.rest.irctc.model.Ticket;

@ExtendWith(MockitoExtension.class)
class ETrainTicketRestControllerTest {

	@InjectMocks
	private ETrainTicketRestController controller; // injected with any mocks below

	@Mock
	private Passanger mockPassanger;

	@Test
	void testBookTicket_withMockPassanger() {
		// Arrange - stub getters on the mocked Passanger
		when(mockPassanger.getFrom()).thenReturn("CityA");
		when(mockPassanger.getTo()).thenReturn("CityB");
		when(mockPassanger.getDateOfJourney()).thenReturn(LocalDate.of(2026, 4, 10));

		// Act
		ResponseEntity<Ticket> resp = controller.bookTicket(mockPassanger);

		// Assert
		assertNotNull(resp);
		assertEquals(HttpStatus.CREATED, resp.getStatusCode());

		Ticket t = resp.getBody();
		assertNotNull(t);
		assertEquals("CityA", t.getFrom());
		assertEquals("CityB", t.getTo());
		assertEquals("CONFIRMED", t.getStatus());
		assertEquals("2350.00 INR", t.getTicketPrice());
		assertEquals(LocalDate.of(2026, 4, 10), t.getDoj());

		// verify mocked getter calls (optional)
		verify(mockPassanger).getFrom();
		verify(mockPassanger).getTo();
		verify(mockPassanger).getDateOfJourney();
	}

	@Test
	void getBookedTicket_returnsTicketWhenExists_andThrowsWhenNotFound() {
		when(mockPassanger.getFrom()).thenReturn("S1");
		when(mockPassanger.getTo()).thenReturn("S2");
		when(mockPassanger.getDateOfJourney()).thenReturn(LocalDate.now());

		ResponseEntity<Ticket> created = controller.bookTicket(mockPassanger);
		Integer ticketNo = created.getBody().getTicketNo();

		ResponseEntity<Ticket> fetched = controller.getBookedTicket(ticketNo);
		assertNotNull(fetched);
		assertEquals(HttpStatus.OK, fetched.getStatusCode());
		assertEquals(ticketNo, fetched.getBody().getTicketNo());

		assertThrows(RuntimeException.class, () -> controller.getBookedTicket(9999999));
	}

	@Test
	void getTicket_byPath_returnsTicketWhenExists_andThrowsWhenNotFound() {
		when(mockPassanger.getFrom()).thenReturn("X");
		when(mockPassanger.getTo()).thenReturn("Y");
		when(mockPassanger.getDateOfJourney()).thenReturn(LocalDate.now());

		ResponseEntity<Ticket> created = controller.bookTicket(mockPassanger);
		Integer ticketNo = created.getBody().getTicketNo();

		ResponseEntity<Ticket> fetched = controller.getTicket(ticketNo);
		assertNotNull(fetched);
		assertEquals(HttpStatus.OK, fetched.getStatusCode());
		assertEquals(ticketNo, fetched.getBody().getTicketNo());

		assertThrows(RuntimeException.class, () -> controller.getTicket(-1));
	}

	// Retrieval tests can stay the same; you may use a real Passanger or mocked
	// one.
}

