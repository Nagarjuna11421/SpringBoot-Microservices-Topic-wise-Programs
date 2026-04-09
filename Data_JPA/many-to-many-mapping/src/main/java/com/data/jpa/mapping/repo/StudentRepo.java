package com.data.jpa.mapping.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.jpa.mapping.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {

}
