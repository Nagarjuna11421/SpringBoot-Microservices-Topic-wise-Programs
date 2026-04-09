package com.data.jpa.mapping;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.data.jpa.mapping.entity.User;
import com.data.jpa.mapping.repo.OrderRepo;
import com.data.jpa.mapping.repo.UserRepo;
import com.data.jpa.mapping.entity.Order;

@SpringBootApplication
public class OneToManyMappingApplication {


	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(OneToManyMappingApplication.class, args);
		
		Order order = new Order();
		order.setOrderName("IPhone 17 Pro");
		order.setOrderedDate(LocalDate.of(2026, 1, 15)); // LocalDate.of(int, int, int) used to set date (year, month, day)
		order.setOrderCategory("Electronics");
		
		
		Order order1 = new Order();
		order1.setOrderName("Chicken Dum Biryani");
		order1.setOrderedDate(LocalDate.of(2026, 02, 13));
		order1.setOrderCategory("Food");
		
		Order order2 = new Order();
		order2.setOrderName("Grapes 1KG");
		order2.setOrderedDate(LocalDate.of(2026, 1, 30)); 
		order2.setOrderCategory("Fruits");
		
		Order order3 = new Order();
		order3.setOrderName("HP Pavilion 14");
		order3.setOrderedDate(LocalDate.of(2026, 2, 4)); 
		order3.setOrderCategory("Electronics");
		
		// conevert order obj into list of obj
		List<Order> orderList = Arrays.asList(order);
		List<Order> nagarjunaOrderList = Arrays.asList(order1, order2,order3);
		
		User user = new User();
		user.setMobileNo(9959120334L);
		user.setUserName("NAGARJUNA BATHULA");
		order.setUser(user);
		order1.setUser(user);
		order2.setUser(user);
		order3.setUser(user);
		user.setOrders(nagarjunaOrderList);
		
		//--------------------------*******************----------------------------
		
		Order o1 = new Order();
		o1.setOrderName("Mutton Fry Biryani");;
		o1.setOrderedDate(LocalDate.of(2025, 12, 31));
		o1.setOrderCategory("Food");
		
		Order o2 = new Order();
		o2.setOrderName("Gulab Jamun");;
		o2.setOrderedDate(LocalDate.of(2026, 1, 14));
		o2.setOrderCategory("Food");
		
		Order o3 = new Order();
		o3.setOrderName("Boat Earphones");;
		o3.setOrderedDate(LocalDate.of(2026, 1, 14));
		o3.setOrderCategory("Electronics");
		
		Order o4 = new Order();
		o4.setOrderName("Hoody");;
		o4.setOrderedDate(LocalDate.of(2026, 2, 15));
		o4.setOrderCategory("Clothes");
		
		List<Order> prasanthOrderList = Arrays.asList(o1, o2, o3 ,o4);
		
		User user2 = new User();
		user2.setUserName("PRASHANTH NEEL");
		user2.setMobileNo(9346765814L);
		o1.setUser(user2);
		o2.setUser(user2);
		o3.setUser(user2);
		o4.setUser(user2);
		user2.setOrders(prasanthOrderList);
		
		UserRepo userRepo = context.getBean(UserRepo.class);
		
		userRepo.save(user);
		
		List<User>usersList = Arrays.asList(user,user2);
		
		userRepo.saveAll(usersList);
		
		
		List<User> userListResp = userRepo.findAll();
		userListResp.forEach(System.out::println);
		
		
		
	}

}
