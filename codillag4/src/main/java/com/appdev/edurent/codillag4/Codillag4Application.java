package com.appdev.edurent.codillag4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication(scanBasePackages = "com.appdev.edurent")
@EnableJpaRepositories(basePackages = "com.appdev.edurent.repository")
@EntityScan(basePackages = "com.appdev.edurent.entity")
public class Codillag4Application {

	public static void main(String[] args) {
		SpringApplication.run(Codillag4Application.class, args);
	}

}
