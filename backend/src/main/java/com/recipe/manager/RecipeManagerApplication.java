package com.recipe.manager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Recipe Manager Spring Boot application
 * Launches the Spring Boot application
 * @author Laura Bracher
 * @version 1.0
 * @since 19/01/26
 */
@SpringBootApplication
public class RecipeManagerApplication {

    /**
     * Main method that serves as the application entry point
     * @param args
     */
    public static void main(String[] args) {
        SpringApplication.run(RecipeManagerApplication.class, args);
    }
}