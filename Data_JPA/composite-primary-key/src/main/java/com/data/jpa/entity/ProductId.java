package com.data.jpa.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;
import lombok.Data;
@Embeddable
@Data
@Table(name="Product_ID")
public class ProductId implements Serializable{
	@Column(name="Product_ID")
	private Integer pid;
	@Column(name="Product_Serial_No")
	private String pSerialNumber;
	
	

}
