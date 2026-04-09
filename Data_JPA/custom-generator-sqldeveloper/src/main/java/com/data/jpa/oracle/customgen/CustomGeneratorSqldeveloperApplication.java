package com.data.jpa.oracle.customgen;

import com.data.jpa.oracle.customgen.entity.OrderEntity;
import com.data.jpa.oracle.customgen.repo.OrderRepo;

import java.awt.desktop.OpenFilesEvent;
import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class CustomGeneratorSqldeveloperApplication {

    private final OrderRepo orderRepo;

    CustomGeneratorSqldeveloperApplication(OrderRepo orderRepo) {
        this.orderRepo = orderRepo;
    }

  	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(CustomGeneratorSqldeveloperApplication.class, args);
		OrderRepo orderRepo = context.getBean(OrderRepo.class);
		
		OrderEntity orderEntity = new OrderEntity();
		orderEntity.setOrderName("Samsung TV");
		orderEntity.setCategory("Electronic");
		
		//orderRepo.save(orderEntity);
		
		OrderEntity orderEntity1 = new OrderEntity();
		orderEntity1.setOrderName("Curtons");
		orderEntity1.setCategory("Cloths");
		
		OrderEntity orderEntity2 = new OrderEntity();
		orderEntity2.setOrderName("Refridgirator");
		orderEntity2.setCategory("Electronics");
		
		OrderEntity orderEntity3 = new OrderEntity();
		orderEntity3.setOrderName("Dining Table");
		orderEntity3.setCategory("Furniture");
		
		OrderEntity orderEntity4 = new OrderEntity();
		orderEntity4.setOrderName("LipStick");
		orderEntity4.setCategory("Cosmotics");
		
		List<OrderEntity> orderList = Arrays.asList(orderEntity1,orderEntity2, orderEntity3, orderEntity4);
		//orderRepo.saveAll(orderList);
		
		OrderEntity oe = new OrderEntity();
		orderRepo.save(oe);
		// Fetch records from DB
		List<OrderEntity> list = orderRepo.findAll();
		list.forEach(System.out::println);
	}

}
