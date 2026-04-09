package com.jpa.spring.profiles;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.jpa.spring.profiles.entity.Coach;
import com.jpa.spring.profiles.repo.CoachRepo;

@SpringBootApplication
public class SpringProfilesDemoApplication {

    private final CoachRepo coachRepo;

    SpringProfilesDemoApplication(CoachRepo coachRepo) {
        this.coachRepo = coachRepo;
    }

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringProfilesDemoApplication.class, args);
		
		CoachRepo coachRepo = context.getBean(CoachRepo.class);
		
		Coach c = new Coach();
		c.setCId(1122001);
		c.setCName("Dravid");
		
		coachRepo.save(c);
	}

}
