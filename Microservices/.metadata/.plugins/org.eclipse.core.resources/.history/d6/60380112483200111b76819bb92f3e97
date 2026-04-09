package com.sbms.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import lombok.Data;

@Data
@RedisHash("employeeHash")
public class Employee {
	
	@Id
	private Integer empNo;
	private String empName;

}
