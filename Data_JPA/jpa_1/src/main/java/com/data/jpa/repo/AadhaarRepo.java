package com.data.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.jpa.entity.Aadhaar;

public interface AadhaarRepo extends JpaRepository<Aadhaar, Long> {
	
	//void update

}
