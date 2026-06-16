package com.library.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.library.entity.User;
import com.library.repository.UserRepository;

@Component
public class UserSeeder
        implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if(userRepository.findByUsername("admin").isEmpty()) {

            User admin = new User();

            admin.setUsername("admin");
            admin.setPassword(
                    passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");

            userRepository.save(admin);
        }

        if(userRepository.findByUsername("staff").isEmpty()) {

            User staff = new User();

            staff.setUsername("staff");
            staff.setPassword(
                    passwordEncoder.encode("staff123"));
            staff.setRole("ROLE_STAFF");

            userRepository.save(staff);
        }
    }
}