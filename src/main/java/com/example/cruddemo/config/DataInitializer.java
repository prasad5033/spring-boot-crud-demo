package com.example.cruddemo.config;

import com.example.cruddemo.entity.User;
import com.example.cruddemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize with sample data
        if (userRepository.count() == 0) {
            userRepository.save(new User("John Doe", "john@example.com", "123 Main St"));
            userRepository.save(new User("Jane Smith", "jane@example.com", "456 Oak Ave"));
            userRepository.save(new User("Bob Johnson", "bob@example.com", "789 Pine Rd"));

            System.out.println("Sample data initialized!");
        }
    }
}