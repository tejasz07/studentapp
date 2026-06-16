package com.tejas.studentapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.tejas.studentapp.entity.User;
import com.tejas.studentapp.exception.InvalidCredentialsException;
import com.tejas.studentapp.repository.UserRepository;
import com.tejas.studentapp.security.JwtUtil;

@Service
public class AuthService {

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Autowired
    private UserRepository repo;

    @Autowired
    private JwtUtil jwtUtil;

    // REGISTER
    public User register(User user) {

        // 🔐 Encrypt password
        user.setPassword(encoder.encode(user.getPassword()));

        return repo.save(user);
    }

    // LOGIN
    public String login(String username, String password) {

        User user = repo.findByUsername(username)
                .orElseThrow(() -> new InvalidCredentialsException("User not found"));

        // ✅ Now user exists → safe to print
        System.out.println("Stored Password: " + user.getPassword());

        if (!encoder.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException("Invalid password");
        }

        return "Login working ✅, JWT: " + jwtUtil.generateToken(username);
    }
}