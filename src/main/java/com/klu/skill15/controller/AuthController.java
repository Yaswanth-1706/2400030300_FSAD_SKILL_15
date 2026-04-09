package com.klu.skill15.controller;

import com.klu.skill15.config.JwtUtil;
import com.klu.skill15.model.User;
import com.klu.skill15.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository repo;

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()
                )
        );

        User dbUser = repo.findByUsername(user.getUsername()).get();

        return jwtUtil.generateToken(dbUser.getUsername(), dbUser.getRole());
    }
}