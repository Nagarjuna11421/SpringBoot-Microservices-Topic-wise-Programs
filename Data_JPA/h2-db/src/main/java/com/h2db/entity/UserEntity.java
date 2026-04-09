package com.h2db.entity;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Component
@Entity
@Data
@RequiredArgsConstructor
@Table(name="USER_TBL")
public class UserEntity {
	
	@Id
	private Integer userId;
	
	private String userName;
	
	private Long mobileNo;

	public UserEntity(Integer userId, String userName, Long mobileNo) {
		this.userId = userId;
		this.userName = userName;
		this.mobileNo = mobileNo;
	}
	
	

}
