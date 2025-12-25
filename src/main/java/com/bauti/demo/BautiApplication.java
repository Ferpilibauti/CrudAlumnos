package com.bauti.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@SpringBootApplication
public class BautiApplication {

	public static void main(String[] args) {
		SpringApplication.run(BautiApplication.class, args);
	}
	
}