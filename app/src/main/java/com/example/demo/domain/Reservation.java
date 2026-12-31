package com.example.demo.domain;

import java.time.LocalDateTime;

import com.example.demo.common.Type;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "reservations")
@Getter @Setter 
@Builder 
@AllArgsConstructor @NoArgsConstructor 
public class Reservation {
    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 255)
    private String reserver;

    @Column (nullable = false)
    private String resource_name;

    @Column (nullable = true)
    private LocalDateTime start_at;

    @Column (nullable = true)
    private LocalDateTime end_at;

    @Column (nullable = false)
    private boolean deleted;
}