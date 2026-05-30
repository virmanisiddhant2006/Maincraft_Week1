package com.maincrafts.contact;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Contact Form Spring Boot backend.
 *
 * Run:  mvn spring-boot:run
 *   OR  mvn package && java -jar target/contact-backend-1.0.0.jar
 *
 * Server starts on http://localhost:8080
 */
@SpringBootApplication
public class ContactApplication {

    public static void main(String[] args) {
        SpringApplication.run(ContactApplication.class, args);
    }
}
