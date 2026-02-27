package com.shreenidhi.firstProject.InternalWorkingOfSpringboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InternalWorkingOfSpringbootApplication implements CommandLineRunner {


    public static void main(String[] args) {
		SpringApplication.run(InternalWorkingOfSpringbootApplication.class, args);
	}

	/*
	Field Dependency Injection
	@Autowired
	(But we usually use Constructor Dependency Injection as it explicitly states on
	what the class is actually depends on
	& we cannot use final if we use @Autowired)
	*/

	private final PaymentService paymentService;

	//Constructor Dependency Injection
	public InternalWorkingOfSpringbootApplication (PaymentService paymentService){
		this.paymentService = paymentService;
	}

	@Override
	public void run(String... args) throws Exception {
		String payment = paymentService.pay();
		System.out.println("Payment done : "+payment);
	}
}
