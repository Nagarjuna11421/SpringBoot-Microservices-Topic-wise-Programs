package com.h2db;

import java.util.Arrays;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.h2db.entity.UserEntity;
import com.h2db.repo.UserRepo;

@SpringBootApplication
public class H2DatabaseApplication {

    

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(H2DatabaseApplication.class, args);
		
		UserRepo userRepo = context.getBean(UserRepo.class);
		
		UserEntity user1 = new UserEntity(01,"Nagarjuna B",9959120334L);
		UserEntity user2 = new UserEntity(02,"Arjun Reddy",9392934921L);
		UserEntity user3 = new UserEntity(03,"Nagaraju",9392996674L);
		UserEntity user4 = new UserEntity(04,"Gunji Pu",9392954921L);
		UserEntity user5 = new UserEntity(05,"Chandu Dev",9182456921L);
		UserEntity user6 = new UserEntity(06,"Varma Rawat",9429214321L);
		UserEntity user7 = new UserEntity(07,"Prasanth", 8328732812L);
		
		userRepo.saveAll(Arrays.asList(user1, user2, user3, user4, user5, user6, user7));
		
		
	
	}

}
