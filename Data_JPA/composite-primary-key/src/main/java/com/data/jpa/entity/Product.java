package com.data.jpa.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="Product")
public class Product {
	
	@EmbeddedId
	@Column(name="ProductId")
	private ProductId productId;
	
	@Column(name="Prodcuct_Name")
	private String ProductName;
	
	@Column(name="Prodcuct_Model")
	private String ProductModel;
	
	@CreationTimestamp()
	@Column(updatable = false, name="MGF_DATE")
	private LocalDate mfgDate;

}
