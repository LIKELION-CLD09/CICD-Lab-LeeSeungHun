package com.example.demo.dto;

import java.time.LocalDateTime;
import java.util.Date;

import com.example.demo.common.Type;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter 
public class ReserveCreateRequest {
    // @NotNull (message = )
    // private Long rsc_id;

    @NotBlank (message = "이름을 정해주세요")
    private String rsc_name;

    @NotNull (message = "타입을 적어주세요")
    private Type type;

    @NotNull (message = "시작 시간을 정해주세요")
    private LocalDateTime start_at;

    @NotNull (message = "끝나는 시간을 정해주세요")
    private LocalDateTime end_at;
}
