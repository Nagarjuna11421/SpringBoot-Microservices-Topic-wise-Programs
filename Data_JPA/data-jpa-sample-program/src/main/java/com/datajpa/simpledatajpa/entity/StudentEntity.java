package com.datajpa.simpledatajpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="STUDENT_TAB")
public class StudentEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="SNO")
	private int sno;
	
	@Column(name="STUDENT_NAME")
	private String studentName;
	
	@Column(name="GENDER")
	private String gender;
	
	@Column(name = "PERCENTAGE")
	private double percentage;
	
	

}

