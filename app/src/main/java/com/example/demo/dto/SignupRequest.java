package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@NoArgsConstructor @AllArgsConstructor 
@Getter 
public class SignupRequest {
    @NotBlank (message = "아이디는 필수입니다.")
    private String username;

    @NotBlank (message = "비밀번호는 필수입니다.")
    private String password;
    
    @NotBlank (message = "닉네임은 필수입니다.")
    private String nickname;
}