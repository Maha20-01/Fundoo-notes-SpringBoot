package com.example.fundoonotes.service;

import com.example.fundoonotes.dto.UserRegisterRequestDto;
import com.example.fundoonotes.dto.UserResponseDto;

import java.util.concurrent.TimeUnit;


public interface UserService {
    UserResponseDto register(UserRegisterRequestDto requestDto);
    String login(String email, String password);
}


