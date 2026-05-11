package com.example.userservice.dto;

import jakarta.persistence.GeneratedValue;
import lombok.Data;


@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
}
