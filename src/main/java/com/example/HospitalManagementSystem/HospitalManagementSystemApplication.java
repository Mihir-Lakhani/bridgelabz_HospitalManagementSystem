/*
 * Starts the hospital Spring Boot application.
 */

package com.example.HospitalManagementSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// Starts the hospital Spring Boot application.
public class HospitalManagementSystemApplication {

	// Start the program from here.
	public static void main(String[] args) {
		SpringApplication.run(HospitalManagementSystemApplication.class, args);

		System.out.println("SERVER IS ON");


	}

}
