package com.example.HungryHubServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.mongodb.core.MongoTemplate;

@SpringBootApplication
public class HungryHubServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(HungryHubServerApplication.class, args);
    }

    @Bean
    CommandLineRunner checkMongoConnection(MongoTemplate mongoTemplate) {
        return args -> {
            try {
                String dbName = mongoTemplate.getDb().getName();
                System.out.println("✅ Connected to MongoDB: " + dbName);
            } catch (Exception e) {
                System.out.println("❌ MongoDB connection FAILED");
                e.printStackTrace();
            }
        };
    }
}