package com.spring.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.jpa.entity.StudentEntity;

public interface StudentRepo extends JpaRepository<StudentEntity, Integer>{

}
