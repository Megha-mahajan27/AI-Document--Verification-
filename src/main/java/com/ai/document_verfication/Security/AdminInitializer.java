package com.ai.document_verfication.Security;




import com.ai.document_verfication.Entity.User;
import com.ai.document_verfication.Repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    public CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            String email = "admin@example.com";
            String password = "Admin@12345";

            User admin = userRepository.findByEmail(email)
                    .orElse(new User());

            admin.setEmail(email);
            admin.setPassword(passwordEncoder.encode(password));
            admin.setRole("ADMIN");

            userRepository.save(admin);

            User savedAdmin = userRepository.findByEmail(email)
                    .orElseThrow();

            boolean passwordMatches = passwordEncoder.matches(
                    password,
                    savedAdmin.getPassword()
            );

            System.out.println("DATABASE PASSWORD MATCH: " + passwordMatches);

            System.out.println("ADMIN PASSWORD RESET SUCCESSFUL");
        };
    }
}




