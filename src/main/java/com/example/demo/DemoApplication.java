package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DemoApplication {

	public static void main(String[] args)
	{
		ApplicationContext context= SpringApplication.run(DemoApplication.class, args);
		System.out.println("Application is working");
		System.out.println("We are also pushing in git hub online ");
		System.out.println("I am in new branch for cash movement part       ");




	}

}
