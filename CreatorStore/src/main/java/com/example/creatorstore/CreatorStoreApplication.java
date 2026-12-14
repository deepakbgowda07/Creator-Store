package com.example.creatorstore;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CreatorStoreApplication {

    public static void main(String[] args) {

        Dotenv dotenv = Dotenv.configure()
                .directory("./")
                .load();

        dotenv.entries().forEach(entry ->
                System.setProperty(entry.getKey(), entry.getValue())
        );

        System.out.println("========== ENV CHECK ==========");
        System.out.println("DB_URL loaded: " +
                (System.getProperty("DB_URL") != null));
        System.out.println("DB_USERNAME loaded: " +
                (System.getProperty("DB_USERNAME") != null));
        System.out.println("DB_PASSWORD loaded: " +
                (System.getProperty("DB_PASSWORD") != null));
        System.out.println("===============================");

        SpringApplication.run(CreatorStoreApplication.class, args);
    }
}