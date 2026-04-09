package com.h2db.vo;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class UserVo {
	
	private Integer uId;
	
	private String uName;
	
	private Long mobileNo;

}
