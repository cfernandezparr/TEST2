package com.example.block10_mongodb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
public class Block10MongodbApplication {
	public static void main(String[] args) {
		SpringApplication.run(Block10MongodbApplication.class, args);
	}
}
