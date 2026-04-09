package com.data.jpa.mapping;

import com.data.jpa.mapping.entity.PersonEntity;
import com.data.jpa.mapping.entity.VoterEntity;
import com.data.jpa.mapping.repo.PersonRepo;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class OneToOneMappingApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(OneToOneMappingApplication.class, args);
		
		VoterEntity voterDetails = new VoterEntity();
		voterDetails.setVoterIdNo("ZEW889213");
		voterDetails.setIssueDate(LocalDate.of(2015,11,30));
		voterDetails.setConstitution("GUNTUR");
		

		PersonEntity person = new PersonEntity();
		person.setPNo(3);
		person.setPName("KALYAN");
		person.setMobileNo(9933944293L);
		person.setAdhar(734792360223L);
		person.setVoter(voterDetails);
		
		PersonRepo personRepo = context.getBean(PersonRepo.class);
		
		personRepo.save(person);
		
	}

}
