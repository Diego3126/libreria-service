package com.empresa.libreriaservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "com.empresa.libreriaservice.domain.model")
@EnableJpaRepositories(basePackages = "com.empresa.libreriaservice.domain.repository")
public class LibreriaServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibreriaServiceApplication.class, args);
    }
}