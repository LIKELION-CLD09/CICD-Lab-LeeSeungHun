package com.example.demo.dto;

import java.util.List;

import com.example.demo.common.Role;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor @NoArgsConstructor 
@Getter 
public class LoginResponse {
    private String username;
    private List<String> roles;
}
