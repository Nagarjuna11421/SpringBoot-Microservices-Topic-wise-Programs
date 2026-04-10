package com.spring.rest.irctc.restcontroller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.spring.rest.irctc.model.Order;

@ExtendWith(MockitoExtension.class)
class OrderRestControllerTest {

	@InjectMocks
	private OrderRestController controller;

	@Mock
	private Order mockOrder;

	@Test
	void bookOrder_setsOrderIdAndReturnsCreated() {
		ResponseEntity<Order> resp = controller.bookOrder(mockOrder);

		assertNotNull(resp);
		assertEquals(HttpStatus.CREATED, resp.getStatusCode());
		assertSame(mockOrder, resp.getBody());

		verify(mockOrder).setOrderId(0);
	}

	@Test
	void getOrderById_returnsOrderWhenExistsAndNullWhenNotFound() {
		controller.bookOrder(mockOrder);

		ResponseEntity<Order> fetched = controller.getOrderById(0);
		assertNotNull(fetched);
		assertEquals(HttpStatus.CREATED, fetched.getStatusCode());
		assertSame(mockOrder, fetched.getBody());

		ResponseEntity<Order> missing = controller.getOrderById(999);
		assertNull(missing);
	}

	@Test
	void getOrder_byRequestParam_returnsOrderWhenExistsAndNullWhenNotFound() {
		controller.bookOrder(mockOrder);

		ResponseEntity<Order> fetched = controller.getOrder(0);
		assertNotNull(fetched);
		assertEquals(HttpStatus.CREATED, fetched.getStatusCode());
		assertSame(mockOrder, fetched.getBody());

		ResponseEntity<Order> missing = controller.getOrder(42);
		assertNull(missing);
	}

}
