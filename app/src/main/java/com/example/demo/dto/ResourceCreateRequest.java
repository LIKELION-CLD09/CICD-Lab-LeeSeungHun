package com.example.demo.dto;

import com.example.demo.common.Type;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter 
public class ResourceCreateRequest {
    @NotBlank (message = "이름을 정해주세요.")
    @Size (max = 100)
    private String name;
    private Type type;
}
