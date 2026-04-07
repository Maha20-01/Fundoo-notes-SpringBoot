package com.example.fundoonotes.dto;

public class UserResponseDto {

    private String firstName;
    private String email;

    // ✅ ADD THIS CONSTRUCTOR
    public UserResponseDto(String firstName, String email) {
        this.firstName = firstName;
        this.email = email;
    }

    // getters
    public String getFirstName() {
        return firstName;
    }

    public String getEmail() {
        return email;
    }
}