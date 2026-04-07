package com.example.fundoonotes.service;

import com.example.fundoonotes.dto.UserRegisterRequestDto;
import com.example.fundoonotes.dto.UserResponseDto;

public interface UserService {
    UserResponseDto register(UserRegisterRequestDto requestDto);
}