package com.example.fundoonotes.service.impl;

import com.example.fundoonotes.dto.UserRegisterRequestDto;
import com.example.fundoonotes.dto.UserResponseDto;
import com.example.fundoonotes.entity.User;
import com.example.fundoonotes.repository.UserRepository;
import com.example.fundoonotes.service.RedisService;
import com.example.fundoonotes.service.UserService;
import com.example.fundoonotes.util.JwtUtil;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;
import java.util.Random;

@Service
public class UserServiceImpl implements UserService {
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Autowired
    private RabbitTemplate rabbitTemplate;


    @Override
    public UserResponseDto register(UserRegisterRequestDto dto) {

        log.info("User registration started");

        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setEmail(dto.getEmail());

        // 🔥 Encrypt password
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        userRepository.save(user);

        // 🔥 SEND MESSAGE TO RABBITMQ
        rabbitTemplate.convertAndSend("userQueue", "User Registered Successfully");

        return new UserResponseDto(dto.getFirstName(), dto.getEmail());
    }

    @Override
    public String login(String email, String password) {

        log.info("User login started");

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        User user = optionalUser.get();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // 🔥 GENERATE JWT
        String token = jwtUtil.generateToken(email);

        log.info("User login successful");

        return token;
    }
    @Autowired
    private RedisService redisService;

    public void sendOtp(String email) {
        String otp = String.valueOf(new Random().nextInt(999999));
        redisService.saveOtp(email, otp);

        System.out.println("OTP: " + otp); // simulation
    }
    public boolean verifyOtp(String email, String otp) {
        String storedOtp = redisService.getOtp(email);
        return otp.equals(storedOtp);
    }


}