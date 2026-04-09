package com.example.fundoonotes.controller;

import com.example.fundoonotes.dto.LoginRequestDto;
import com.example.fundoonotes.dto.UserRegisterRequestDto;
import com.example.fundoonotes.service.TokenBlacklistService;
import com.example.fundoonotes.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private TokenBlacklistService tokenBlacklistService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRegisterRequestDto dto) {
        return ResponseEntity.ok(userService.register(dto));
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto request) {

        String token = userService.login(request.getEmail(), request.getPassword());

        return ResponseEntity.ok(token);
    }
    @GetMapping("/test")
    public String test() {
        return "Working!";
    }
    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            tokenBlacklistService.blacklistToken(token);
        }

        return "Logged out successfully";
    }

}