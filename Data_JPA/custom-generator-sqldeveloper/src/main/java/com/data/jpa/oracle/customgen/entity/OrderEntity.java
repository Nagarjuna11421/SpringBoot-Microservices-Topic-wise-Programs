package com.data.jpa.oracle.customgen.entity;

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
@Table(name="ORDER_TBL")
public class OrderEntity {
	
	@Id
	@GenericGenerator(name = "order_id_gen", strategy = "com.data.jpa.oracle.customgen.generator.OrderIdGenerator")
	@GeneratedValue(generator = "order_id_gen")
	@Column(name="ORDER_ID")
	private String orderId;
	
	@Column(name="ORDER_NAME")
	private String orderName;
	
	@Column(name="CATEGORY")
	private String category;
	
	@CreationTimestamp
	@Column(name="ORDERED_DATE", updatable = false)
	private LocalDate orderedDate;

}
