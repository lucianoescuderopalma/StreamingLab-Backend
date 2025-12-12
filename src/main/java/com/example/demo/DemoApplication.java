package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

    @Bean
    CommandLineRunner init(UserRepository repo) {
        return args -> {
            repo.save(new User("Admin", "admin@streaminglab.com", "admin123", "ADMIN"));
            repo.save(new User("Usuario", "user@streaminglab.com", "user123", "USER"));
        };
    }
}
