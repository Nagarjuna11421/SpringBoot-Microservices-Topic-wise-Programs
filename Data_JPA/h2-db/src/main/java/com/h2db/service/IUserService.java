package com.h2db.service;

import java.util.List;
import java.util.Optional;

import com.h2db.entity.UserEntity;
import com.h2db.vo.UserVo;

public interface IUserService {
	
	public String getMessage();
	
	public Optional<UserVo> getUserData(int id);
	
	public List<UserVo> getAllUsers();
	
	public UserVo sendUser(UserEntity user);

}
