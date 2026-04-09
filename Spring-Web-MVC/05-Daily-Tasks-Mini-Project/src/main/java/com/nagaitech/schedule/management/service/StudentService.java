package com.nagaitech.schedule.management.service;

import java.security.NoSuchAlgorithmException;

import com.nagaitech.schedule.management.vo.StudentVo;

public interface StudentService {
	
	public void saveStudent(StudentVo studentVo)  throws NoSuchAlgorithmException;
	
	

}
