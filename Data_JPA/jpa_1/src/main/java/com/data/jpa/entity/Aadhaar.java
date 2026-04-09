package com.data.jpa.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "AADHAAR_TAB")
public class Aadhaar {
	@Id
	@Column(name = "AADHAAR_NUMBER")
	private long aadhaarId;
	@Column(name = "NAME")
	private String name;
	@Column(name = "MOBILE")
	private long mobileNumber;
	@CreationTimestamp
	@Column(name = "CREATED_ON", updatable = false)
	private LocalDateTime createdOn;
	@UpdateTimestamp
	@Column(name = "UPDATED_ON", insertable = false)
	private LocalDateTime updatedOn;
	@Column(name = "REASON_REMARKS")
	private String reasonToUpdate;
	
	public Aadhaar() {
		// TODO Auto-generated constructor stub
	}
	
	public Aadhaar(long aadhaarId, String name, long mobileNumber) {
		this.aadhaarId = aadhaarId;
		this.name = name;
		this.mobileNumber = mobileNumber;
	}
	

}
