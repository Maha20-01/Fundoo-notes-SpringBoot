package com.example.fundoonotes.service.impl;

import com.example.fundoonotes.dto.UserRegisterRequestDto;
import com.example.fundoonotes.dto.UserResponseDto;
import com.example.fundoonotes.entity.User;
import com.example.fundoonotes.repository.UserRepository;
import com.example.fundoonotes.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class UserServiceImpl implements UserService {
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserResponseDto register(UserRegisterRequestDto dto) {


        log.info("User registration started");
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        userRepository.save(user);

        return new UserResponseDto(dto.getFirstName(), dto.getEmail());
    }
}