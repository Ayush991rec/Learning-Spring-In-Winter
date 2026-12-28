package com.SpringCoreConcepts.SpringCoreConcepts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class SpringCoreConceptsApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringCoreConceptsApplication.class, args);
	}
	UserService userService;

	@Override
	public void run(String... args) {
		userService.saveUser("mai hi hun giyaan");
	}

}
