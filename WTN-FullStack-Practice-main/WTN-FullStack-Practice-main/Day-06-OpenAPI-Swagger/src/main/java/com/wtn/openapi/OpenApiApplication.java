package com.wtn.openapi;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Student Management REST API",
                version = "1.0.0",
                description = "WTN Day-06 OpenAPI / Swagger Documentation for Student CRUD APIs",
                contact = @Contact(name = "Raghavendra", email = "raghavendra@example.edu")
        )
)
public class OpenApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(OpenApiApplication.class, args);
    }
}
