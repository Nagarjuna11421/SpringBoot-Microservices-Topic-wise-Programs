package com.data.jpa;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.data.jpa.entity.Product;
import com.data.jpa.entity.ProductId;
import com.data.jpa.repo.ProductRepo;

@SpringBootApplication
public class CompositePrimaryKeyApplication {

    private final ProductRepo productRepo;

    CompositePrimaryKeyApplication(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(CompositePrimaryKeyApplication.class, args);
		ProductRepo productRepo = context.getBean(ProductRepo.class);
		
		ProductId productId = new ProductId();
		productId.setPid(1001);
		productId.setPSerialNumber("AMBMPRO-LAPTOP-1001");
		
		Product product = new Product();
		product.setProductId(productId);
		product.setProductName("HP Laptop");
		product.setProductModel("Pavilion 14");
		
		ProductId productId1 = new ProductId();
		productId1.setPid(1001);
		productId1.setPSerialNumber("AMBMPRO-LAPTOP-1002");
		
		Product product1 = new Product();
		product1.setProductId(productId1);
		product1.setProductName("Dell Laptop");
		product1.setProductModel("Lattitude 114");
		
		//productRepo.save(product);
		ProductId productId2 = new ProductId();
		productId2.setPid(1002);
		productId2.setPSerialNumber("AMBMPRO-MOBILE-1001");
		
		Product product2 = new Product();
		product2.setProductId(productId2);
		product2.setProductName("IPhone");
		product2.setProductModel("17 Pro");
		
		ProductId productId3 = new ProductId();
		productId3.setPid(1001);
		productId3.setPSerialNumber("AMBMPRO-MOBILE-1001");
		
		Product product3 = new Product();
		product3.setProductId(productId3);
		product3.setProductName("Redmi");
		product3.setProductModel("10 Prime");
		
		
		ProductId productId4 = new ProductId();
		productId4.setPid(1002);
		productId4.setPSerialNumber("AMBMPRO-LAPTOP-1002");
		
		Product product4= new Product();
		product4.setProductId(productId4);
		product4.setProductName("HP Laptop");
		product4.setProductModel("EliteBook 17 Pro");
		
		ProductId productId5 = new ProductId();
		productId5.setPid(1003);
		productId5.setPSerialNumber("AMBMPRO-LAPTOP-1003");
		
		Product product5 = new Product();
		product5.setProductId(productId5);
		product5.setProductName("APPLE Laptop");
		product5.setProductModel("MacBook Pro 3");
		
		ProductId productId6 = new ProductId();
		productId6.setPid(1003);
		productId6.setPSerialNumber("AMBMPRO-LAPTOP-1004");
		
		Product product6 = new Product();
		product6.setProductId(productId6);
		product6.setProductName("ASUS Laptop");
		product6.setProductModel("VivoBook 20");
		
		List<Product> productList = Arrays.asList(product,product1, product2, product3, product4, product5, product6);
		//productRepo.saveAll(productList);
		
		List<Product> allProductResp = productRepo.findAll();
		//allProductResp.forEach(System.out::println);
		ProductId id = new ProductId();
		id.setPid(1001);
		id.setPSerialNumber("AMBMPRO-LAPTOP-1002");
		Optional<Product> byId = productRepo.findById(id);
		if(byId.isPresent()) {
			System.out.println(byId.get());
		}
		
	}

}
