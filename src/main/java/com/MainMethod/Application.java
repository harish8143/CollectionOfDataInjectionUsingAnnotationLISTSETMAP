package com.MainMethod;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.ApplicationEntities.Address;
import com.ApplicationEntities.Customer;
import com.ApplicationEntities.Nominee;

public class Application {
	public static void main (String[]args) {
		ApplicationContext context =new AnnotationConfigApplicationContext(ConfigurationFile.class);
		System.out.println("This is Configuration File");
		Customer customer=context.getBean("customer",Customer.class);
		Address address=context.getBean("address",Address.class);
		Nominee nominee =context.getBean("nominee",Nominee.class);
		System.out.println(customer);
		System.out.println(address);
		System.out.println(nominee);
	}

}
