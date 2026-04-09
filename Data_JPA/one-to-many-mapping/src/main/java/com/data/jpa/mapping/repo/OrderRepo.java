package com.data.jpa.mapping.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.jpa.mapping.entity.Order;

public interface OrderRepo extends JpaRepository<Order, Integer> {

}
