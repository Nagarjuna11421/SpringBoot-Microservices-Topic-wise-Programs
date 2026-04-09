package com.data.jpa.customgen;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.data.jpa.customgen.entity.PatientOpEntity;
import com.data.jpa.customgen.repo.PatientOpRepo;

@SpringBootApplication
public class CustomGeneratorMysqlApplication {

  
	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(CustomGeneratorMysqlApplication.class, args);
		PatientOpRepo patientOpRepo = context.getBean(PatientOpRepo.class);
		
		PatientOpEntity patientOpEntity = new PatientOpEntity();
		patientOpEntity.setPatientName("Ramya Kumari");
		patientOpEntity.setGender("FEMALE");
		patientOpEntity.setCause("Typhoid");
		patientOpEntity.setFee(5000.0f);
		
		PatientOpEntity patientOpEntity1 = new PatientOpEntity();
		patientOpEntity1.setPatientName("Kumar Datt");
		patientOpEntity1.setGender("MALE");
		patientOpEntity1.setCause("General CheckUp");
		patientOpEntity1.setFee(1500.0f);
		
		PatientOpEntity patientOpEntity2 = new PatientOpEntity();
		patientOpEntity2.setPatientName("Sandya M");
		patientOpEntity2.setGender("FEMALE");
		patientOpEntity2.setCause("General CheckUp");
		patientOpEntity2.setFee(1500.0f);
		
		PatientOpEntity patientOpEntity3 = new PatientOpEntity();
		patientOpEntity3.setPatientName("Naveen Rawat");
		patientOpEntity3.setGender("MALE");
		patientOpEntity3.setCause("Migrane");
		patientOpEntity3.setFee(7500.0f);
		
		PatientOpEntity patientOpEntity4 = new PatientOpEntity();
		patientOpEntity4.setPatientName("Swamy");
		patientOpEntity4.setGender("MALE");
		patientOpEntity4.setCause("Body Pains");
		patientOpEntity4.setFee(1000.0f);
		
		patientOpRepo.save(patientOpEntity);
		List<PatientOpEntity> pList = Arrays.asList(patientOpEntity1, patientOpEntity2,patientOpEntity3,patientOpEntity4);
		patientOpRepo.saveAll(pList);
		
		List<PatientOpEntity> allpatients = patientOpRepo.findAll();
		allpatients.forEach(System.out::println);
		
	}

}
