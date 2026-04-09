package com.spring.web.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="STUDENT_TBL")
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="STUDENT_NO")
	private Integer sno;
	
	@Column(name="STUDENT_NAME")
	private String sName;
	
	@Column(name="Class")
	private String sClass;
	
	@Column(name="AGE")
	private Integer age;
	
	@Column(name="GENDER")
	private String gender;
	
	@Column(name="ADDRESS")
	private String address;
	
	@Column(name="STATE")
	private String state;

}
