package com.ai.document_verfication.Service;




import com.ai.document_verfication.Entity.User;
import com.ai.document_verfication.Repository.UserRepository;

import com.ai.document_verfication.dto.LoginRequest;
import com.ai.document_verfication.dto.LoginResponse;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                    new RuntimeException("User not found")
                );

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {
        	System.out.println("LOGIN EMAIL: " + request.getEmail());

        	System.out.println("REQUEST PASSWORD LENGTH: "
        	        + (request.getPassword() == null
        	        ? -1 : request.getPassword().length()));

        	System.out.println("EXPECTED PASSWORD MATCH: "
        	        + passwordEncoder.matches(
        	                "Admin@12345",
        	                user.getPassword()));

        	System.out.println("REQUEST PASSWORD MATCH: "
        	        + passwordEncoder.matches(
        	                request.getPassword(),
        	                user.getPassword()));

            
        }

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );

        return new LoginResponse(
                token,
                "Login successful"
        );
    }
}
