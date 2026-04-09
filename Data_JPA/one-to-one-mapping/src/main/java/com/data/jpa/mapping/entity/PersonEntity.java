package com.data.jpa.mapping.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name="PERSON_TBL")
public class PersonEntity{
	
	private Integer pNo;
	
	private String pName;
	
	@Id
	private Long adhar;
	
	private Long mobileNo;
	
	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name="voter_sno")
	private VoterEntity voter;
	
}
