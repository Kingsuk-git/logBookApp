package com.project.logBookApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class LogBookApplication {

	public static void main(String[] args) {
		SpringApplication.run(LogBookApplication.class, args);
	}

}
