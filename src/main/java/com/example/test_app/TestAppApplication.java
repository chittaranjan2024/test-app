package com.example.test_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class TestAppApplication {

	@RequestMapping("/")
	public String hello() {
		return "Hello, World!"; 
	}

	@RequestMapping("/")
	public String test() {
		return "Hello, World!"; 
	}
	public static void main(String[] args) {
		SpringApplication.run(TestAppApplication.class, args);
	}

}
