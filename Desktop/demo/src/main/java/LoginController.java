package com.example.demo.controller;

import com.example.demo.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {

        // Fake validation (replace with DB check)
        if (username.equals("admin") && password.equals("1234")) {
            return jwtUtil.generateToken(username);
        }
        return "Invalid Credentials";
    }
}
