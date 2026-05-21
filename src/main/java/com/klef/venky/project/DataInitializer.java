package com.klef.venky.project;

import com.klef.venky.project.entity.Admin;
import com.klef.venky.project.repository.AdminRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    @Value("${admin.default.username:admin}")
    private String adminUsername;

    @Value("${admin.default.password:admin123}")
    private String adminPassword;

    @Bean
    CommandLineRunner initAdmin(AdminRepository adminRepository) {
        return args -> {
            if (adminRepository.count() == 0) {
                Admin admin = new Admin();
                admin.setUsername(adminUsername);
                admin.setPassword(adminPassword);
                adminRepository.save(admin);
                logger.info("Default admin created successfully.");
            }
        };
    }
}
