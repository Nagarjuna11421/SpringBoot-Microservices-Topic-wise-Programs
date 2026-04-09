package com.data.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="student")
public class Student {
	@Id
	@Column(name="Sno")
	private Integer studentId;
	@Column(name="Name")
	private String studentName;
	@Column(name="Gender")
	private String gender;
	@Column(name="Marks")
	private Integer marks;
	@Column(name="Rank_No")
	private Integer rank;
	
	public Student() {
	
	}

	public Student(Integer studentId, String studentName, String gender, Integer marks, Integer rank) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.gender = gender;
		this.marks = marks;
		this.rank = rank;
	}

}
