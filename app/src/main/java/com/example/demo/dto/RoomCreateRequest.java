package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter 
public class RoomCreateRequest {
    @NotBlank (message = "이름을 정해주세요.")
    @Size (max = 100)
    private String name;
}
