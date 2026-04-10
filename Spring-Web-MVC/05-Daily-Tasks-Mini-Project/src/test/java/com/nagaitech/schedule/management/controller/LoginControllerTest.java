package com.nagaitech.schedule.management.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

import com.nagaitech.schedule.management.service.impl.StudentServiceImpl;
import com.nagaitech.schedule.management.vo.LoginVo;

@ExtendWith(MockitoExtension.class)
class LoginControllerTest {

	@Mock
	private StudentServiceImpl serviceImpl;

	@InjectMocks
	private LoginController controller;

	@Test
	void testValidateLoagin_success() throws Exception {
		LoginVo login = new LoginVo();
		login.setEmail("nag@gmail.com");
		login.setPassword("pwd");

		when(serviceImpl.validateLogin(login)).thenReturn(true);

		Model model = new ExtendedModelMap();
		String view = controller.validateLoagin(login, model);

		assertEquals("task", view);
		// No error attribute should be present
		assertNull(model.getAttribute("error"));
	}

	@Test
	void testValidateLoagin_failure() throws Exception {
		LoginVo login = new LoginVo();
		login.setEmail("nag@gmail.com");
		login.setPassword("wrongpwd");

		when(serviceImpl.validateLogin(login)).thenReturn(false);

		Model model = new ExtendedModelMap();
		String view = controller.validateLoagin(login, model);

		assertEquals("login", view);
		assertEquals("Invalid Email or Password", model.getAttribute("error"));
	}

	@Test
	void testStudentHome() {
		String view = controller.studentHome();
		assertEquals("task", view);
	}

}
