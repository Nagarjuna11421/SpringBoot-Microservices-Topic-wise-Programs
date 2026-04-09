package com.jpa.spring.profiles;

import com.jpa.spring.profiles.entity.Coach;
import com.jpa.spring.profiles.repo.CoachRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringProfilesApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringProfilesApplication.class, args);

		CoachRepo coachRepo = context.getBean(CoachRepo.class);

		Coach c = new Coach();
		c.setCId(10001);
		c.setCName("Nandu");

		//coachRepo.save(c);
	}

}
