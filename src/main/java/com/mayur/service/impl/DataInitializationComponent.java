package com.mayur.service.impl;

import com.mayur.domain.UserRole;
import com.mayur.model.User;
import com.mayur.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializationComponent implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;



    @Override
    public void run(String... args) {
        initializeAdminUser();
    }

    private void initializeAdminUser() {
        String adminUsername = "mayursonagra4@gmail.com";

        if (userRepository.findByEmail(adminUsername)==null) {
            User adminUser = new User();

            adminUser.setPassword(passwordEncoder.encode("Mayur@2006"));
            adminUser.setFullName("Mayur Sonagra");
            adminUser.setEmail(adminUsername);
            adminUser.setVerified(true);
            adminUser.setRole(UserRole.ROLE_ADMIN);
            adminUser.setPhone("8780516721");

            User admin=userRepository.save(adminUser);
        }
    }
}

