package com.data.jpa.customgen.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.data.jpa.customgen.entity.PatientOpEntity;

public interface PatientOpRepo extends JpaRepository<PatientOpEntity, String>{


}
