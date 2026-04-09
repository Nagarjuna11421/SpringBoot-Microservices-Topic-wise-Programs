package com.spring.web.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="STUDENT_ENROLLMENT_TAB")
public class StudentEntity {
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY)
	private Integer sno;
	private String sname;
	private String email;
	private String gender;
	private String course;
	private String timings;
	
	

}
