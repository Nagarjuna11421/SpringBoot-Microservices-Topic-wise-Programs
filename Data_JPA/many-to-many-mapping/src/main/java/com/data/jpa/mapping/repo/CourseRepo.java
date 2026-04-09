package com.data.jpa.mapping.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.jpa.mapping.entity.Course;

public interface CourseRepo extends JpaRepository<Course, Integer>{

}
