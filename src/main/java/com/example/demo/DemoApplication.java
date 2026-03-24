package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        // Start Spring Boot application
        ApplicationContext context = SpringApplication.run(DemoApplication.class, args);

        // Get Student bean from Spring container
        Student student = context.getBean(Student.class);

        // Display injected values
        student.displayStudentInfo();
    }
}