package com.nagaitech.schedule.management.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.security.NoSuchAlgorithmException;
import static org.mockito.Mockito.verify;
import org.springframework.ui.ExtendedModelMap;

import com.nagaitech.schedule.management.vo.LoginVo;
import com.nagaitech.schedule.management.vo.StudentVo;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.servlet.ModelAndView;

import com.nagaitech.schedule.management.service.StudentService;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

	@Mock
	private StudentService studentService;

	@InjectMocks
	private StudentController controller;

	@Test
	void testLoadHomePage() {
		// Act
		ModelAndView mav = controller.loadHomePage();

		// Assert
		assertNotNull(mav, "ModelAndView should not be null");
		assertEquals("homepage", mav.getViewName(), "View name should be 'homepage'");
		// Model should be empty for this controller method
		assertTrue(mav.getModel().isEmpty(), "Model should be empty for the home page");
	}

	@Test
	void testLoadHomePageAgain() {
		ModelAndView mav = controller.loadHomePageAgain();
		assertNotNull(mav, "ModelAndView should not be null");
		assertEquals("homepage", mav.getViewName(), "View name should be 'homepage'");
		assertTrue(mav.getModel().isEmpty(), "Model should be empty for the home page");
	}

	@Test
	void testToLogin() {
		ExtendedModelMap model = new ExtendedModelMap();
		String view = controller.toLogin(model);

		assertEquals("login", view, "View name should be 'login'");
		assertTrue(model.containsAttribute("login"), "Model should contain 'login' attribute");
		Object loginObj = model.get("login");
		assertNotNull(loginObj, "Login attribute should not be null");
		assertTrue(loginObj instanceof LoginVo, "Login attribute should be of type LoginVo");
	}

	@Test
	void testLoadRegisterForm() {
		StudentVo vo = new StudentVo();
		String view = controller.loadRegisterForm(vo);
		assertEquals("register", view, "View name should be 'register'");
	}

	@Test
	void testHandleRegisterButton() throws NoSuchAlgorithmException {
		StudentVo vo = new StudentVo();
		vo.setStudentName("nag");

		String view = controller.handleRegisterButton(vo);

		assertEquals("/register", view, "Should return '/register' after handling form");
		verify(studentService).saveStudent(vo);
	}

}
