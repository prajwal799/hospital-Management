package com.hospitalManagementSystem.hospital_Management_System_Spring_boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class HospitalManagementSystemSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalManagementSystemSpringBootApplication.class, args);
	}

	@GetMapping("/hello")
	public String hello() {
		return "Hello world";
	}

}
