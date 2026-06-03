package com.fitness.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UserserviceApplication {

	public static void main(String[] args) {
        System.out.println("Started server");
		SpringApplication.run(UserserviceApplication.class, args);
        System.out.println("Application running successfully");
	}
}
