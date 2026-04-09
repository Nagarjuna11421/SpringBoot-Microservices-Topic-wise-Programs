package com.data.jpa.mapping.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.data.jpa.mapping.entity.VoterEntity;

@Repository
public interface VoterRepo extends JpaRepository<VoterEntity, Integer> {
	

}
