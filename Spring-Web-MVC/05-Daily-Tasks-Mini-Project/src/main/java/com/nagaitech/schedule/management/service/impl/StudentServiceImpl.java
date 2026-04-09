package com.nagaitech.schedule.management.service.impl;

import java.security.NoSuchAlgorithmException;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nagaitech.schedule.management.entity.StudentEntity;
import com.nagaitech.schedule.management.repo.StudentRepository;
import com.nagaitech.schedule.management.service.StudentService;
import com.nagaitech.schedule.management.utils.PazzwordUtils;
import com.nagaitech.schedule.management.vo.LoginVo;
import com.nagaitech.schedule.management.vo.StudentVo;


@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentRepository studentRepository;
	
	
	
	@Override
	public void saveStudent(StudentVo studentVo) throws NoSuchAlgorithmException {
		StudentEntity studentEntity = new StudentEntity();
		BeanUtils.copyProperties(studentVo, studentEntity);
		
		String pazzword = studentEntity.getPazzword();
		String encryptedPzwd = PazzwordUtils.encryptPzwd(pazzword);
		studentEntity.setPazzword(encryptedPzwd);
		
		
		studentRepository.save(studentEntity);
		
	}
	
	public boolean validateLogin(LoginVo loginVo) throws NoSuchAlgorithmException {
		
		String email = loginVo.getEmail();
		String pazzword = loginVo.getPassword();
	
		StudentEntity studentEnitytResp = studentRepository.findByEmail(email);
		if(studentEnitytResp!=null) {
		
		String encryptPzwd = PazzwordUtils.encryptPzwd(pazzword);
		
		String entity_pazzword = studentEnitytResp.getPazzword();
		String entity_email = studentEnitytResp.getEmail();
		
		if( email.equals(entity_email) && encryptPzwd.equals(entity_pazzword)) {
			
			return true;
		}
		
		}
		
		return false;
	}

}
