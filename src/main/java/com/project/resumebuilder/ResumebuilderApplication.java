package com.project.resumebuilder;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;

@SpringBootApplication
public class ResumebuilderApplication {

	public static void main(String[] args) {
		SpringApplication.run(ResumebuilderApplication.class, args);
	}


	@Bean
	CommandLineRunner test(MongoTemplate mongoTemplate) {
		return args -> {
			System.out.println("Database Name = " + mongoTemplate.getDb().getName());
			System.out.println("Mongo DB Object = " + mongoTemplate.getDb());
		};
	}
	}
