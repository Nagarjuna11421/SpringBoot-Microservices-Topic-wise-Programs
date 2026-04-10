package com.nagaitech.schedule.management.service.impl;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import org.mockito.ArgumentCaptor;

import java.security.NoSuchAlgorithmException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.nagaitech.schedule.management.vo.StudentVo;
import com.nagaitech.schedule.management.entity.StudentEntity;
import com.nagaitech.schedule.management.repo.StudentRepository;
import com.nagaitech.schedule.management.utils.PazzwordUtils;
import com.nagaitech.schedule.management.vo.LoginVo;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

	@Mock
	private StudentRepository repository;

	@InjectMocks
	private StudentServiceImpl serviceImpl;
	
	@Test
	void testSaveStudent() throws NoSuchAlgorithmException {

		// 1. Prepare input VO
		StudentVo studentVo = new StudentVo();
		studentVo.setEmail("nag@gmail.com");
		studentVo.setStudentName("nag");
		studentVo.setGender("male");
		studentVo.setMobile(9949L);
		studentVo.setPazzword("plainPwd123");

		// 2. Stub repository.save to return the passed entity (or a new one)
		when(repository.save(any(StudentEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

		// 3. Call the method under test
		serviceImpl.saveStudent(studentVo);

		// 4. Capture the saved entity and verify password was encrypted
		ArgumentCaptor<StudentEntity> captor = ArgumentCaptor.forClass(StudentEntity.class);
		verify(repository).save(captor.capture());
		StudentEntity saved = captor.getValue();

		String expectedHash = PazzwordUtils.encryptPzwd("plainPwd123");
		assertEquals(expectedHash, saved.getPazzword(), "Password should be encrypted before saving");
		assertEquals("nag@gmail.com", saved.getEmail());
		assertEquals("nag", saved.getStudentName());
	}

	@Test
	void testValidateLogin() throws NoSuchAlgorithmException {

		// 1. Setup Input Data
		LoginVo loginVo = new LoginVo();
		loginVo.setEmail("nag@gmail.com");
		loginVo.setPassword("Abcv@1234");

		// 2. Setup Mock Database Response (The "Stored" Student)
		StudentEntity storedStudent = new StudentEntity();
		storedStudent.setEmail("nag@gmail.com");
		// Important: This must match what PazzwordUtils.encryptPzwd("Abcv@1234") produces
		String expectedHash = PazzwordUtils.encryptPzwd("Abcv@1234");
		storedStudent.setPazzword(expectedHash);

		// 3. Stubbing: Tell the mock repository to return our stored student
		when(repository.findByEmail("nag@gmail.com")).thenReturn(storedStudent);

		// 4. Action: Call the SERVICE method
		boolean result = serviceImpl.validateLogin(loginVo);

		// 5. Assertion: We expect TRUE because email and password match
		assertEquals(true, result, "Login should succeed with correct credentials");
	}

}
