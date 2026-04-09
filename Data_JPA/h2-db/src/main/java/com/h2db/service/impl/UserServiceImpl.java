package com.h2db.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.h2db.entity.UserEntity;
import com.h2db.service.IUserService;
import com.h2db.vo.UserVo;

@Service
public class UserServiceImpl implements IUserService {

	@Override
	public String getMessage() {
		String msg = "Welcome to AshokT, Nagarjuna";
		return msg;
	}

	@Override
	public Optional<UserVo> getUserData(int id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<UserVo> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserVo sendUser(UserEntity user) {
		// TODO Auto-generated method stub
		return null;
	}

}
