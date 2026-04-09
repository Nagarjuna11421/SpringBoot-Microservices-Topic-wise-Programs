package com.jpa.spring.profiles.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpa.spring.profiles.entity.Coach;

public interface CoachRepo extends JpaRepository<Coach, Integer>{

}
