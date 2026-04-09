package com.jpa.spring.profiles.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Coach {
	
	@Id
	private Integer cId;
	
	private String cName;
	

}
