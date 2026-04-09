package com.jpa.spring.profiles.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jpa.spring.profiles.entity.Coach;

@Repository
public interface CoachRepo extends JpaRepository<Coach, Integer> {

}
