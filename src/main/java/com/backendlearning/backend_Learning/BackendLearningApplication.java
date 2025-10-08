package com.backendlearning.backend_Learning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
//@ComponentScan(basePackages = "com.backendlearning.backend_Learning")
public class BackendLearningApplication {

	public static void main(String[] args) {

		SpringApplication.run(BackendLearningApplication.class, args);
	}

}
