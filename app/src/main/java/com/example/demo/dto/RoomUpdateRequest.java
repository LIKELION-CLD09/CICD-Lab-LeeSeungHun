package com.example.demo.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class RoomUpdateRequest {
    
    @NotBlank (message = "이름을 정해주세요.")
    @Size (max = 100)
    private String name;
}
