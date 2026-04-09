package com.data.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.data.jpa.entity.Product;
import com.data.jpa.entity.ProductId;

@Repository
public interface ProductRepo extends JpaRepository<Product, ProductId>{

}
