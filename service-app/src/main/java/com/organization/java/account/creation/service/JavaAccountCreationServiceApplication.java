package com.organization.java.account.creation.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableJpaRepositories
@EnableKafka
public class JavaAccountCreationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavaAccountCreationServiceApplication.class, args);
	}
		
}
