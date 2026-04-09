package com.data.jpa.oracle.customgen.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.jpa.oracle.customgen.entity.OrderEntity;

public interface OrderRepo extends JpaRepository<OrderEntity, String>{

}
