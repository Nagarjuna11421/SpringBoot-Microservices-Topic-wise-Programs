package com.spring.core.beans;

import org.springframework.beans.factory.support.BeanDefinitionReader;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

public class Test {

	public static void main(String[] args) {

		// Using BeanFactory --> it's a LAZY Loading
		// XmlBeanfactory  class is deprecated
		//Resource resource2 = new FileSystemResource("D:\\SBMS_Practice\\Spring_Core\\01-dependency-injection\\src\\main\\resources");
		
		/*
		 * Resource resource = new ClassPathResource("bean.xml");
		 * DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
		 * BeanDefinitionReader reader = new XmlBeanDefinitionReader(factory);
		 * reader.loadBeanDefinitions(resource);
		 * 
		 * Car car = factory.getBean(Car.class); car.drive();
		 */
		
		// Using ApllicationContext --> EAGER Loading for singleton beans
		
		ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");
		Car car = context.getBean(Car.class);
		car.drive();
	}

}
