package com.data.jpa.customgen.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "PATIENT_TBL")
public class PatientOpEntity {

	@Id
	@Column(name = "PATIENT_ID")
	@GenericGenerator(name = "patient_id_gen", strategy = "com.data.jpa.customgen.generator.PatientIdGenerator")
	@GeneratedValue(generator = "patient_id_gen")
	private String patientId;

	@Column(name = "PATIENT_NAME")
	private String patientName;

	@Column(name = "CAUSE")
	private String cause;

	@CreationTimestamp
	@Column(name = "OP_ISSUE_DATE", updatable = false)
	private LocalDate opIssueOn;

	@Column(name = "FEE")
	private Float fee;

	@Column(name = "GENDER")
	private String gender;

}
