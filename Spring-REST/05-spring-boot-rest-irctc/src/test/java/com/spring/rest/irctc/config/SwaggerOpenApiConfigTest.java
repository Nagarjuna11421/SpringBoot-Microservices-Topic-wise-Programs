package com.spring.rest.irctc.config;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@ExtendWith(MockitoExtension.class)
class SwaggerOpenApiConfigTest {
	@InjectMocks
	private SwaggerOpenApiConfig cfg;

	@Mock
	private Info mockInfo;

	@Mock
	private Contact mockContact;

	@Mock
	private OpenAPI mockOpenAPI;

	@Test
	void customOpenAPI_returnsOpenAPIWithExpectedInfo() {
		OpenAPI api = cfg.customOpenAPI();

		assertNotNull(api);

		Info info = api.getInfo();
		assertNotNull(info);

		assertEquals("ETrain Rest Controller", info.getTitle());
		assertEquals("1.0.0", info.getVersion());
		assertTrue(info.getDescription() != null && info.getDescription().contains("ETrainRestController"));

		Contact contact = info.getContact();
		assertNotNull(contact);
		assertEquals("Nagarjuna B", contact.getName());
		assertEquals("naga.arjuna0809@gmail.com", contact.getEmail());
	}

	@Test
	void customOpenAPI_returnsDistinctInstancesOnMultipleCalls() {
		OpenAPI api1 = cfg.customOpenAPI();
		OpenAPI api2 = cfg.customOpenAPI();

		assertNotSame(api1, api2);
		assertNotSame(api1.getInfo(), api2.getInfo());
		assertEquals(api1.getInfo().getTitle(), api2.getInfo().getTitle());
	}

}
