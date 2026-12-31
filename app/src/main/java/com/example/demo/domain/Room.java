package com.example.demo.domain;

import java.time.LocalDateTime;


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
@Table (name = "rooms")
@Getter @Setter 
@Builder 
@AllArgsConstructor @NoArgsConstructor 
public class Room {
    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 255)
    private String name;

    @Column (nullable = true)
    private Long borrower_id;

    @Column (nullable = false)
    private boolean can_borrow;

    @Column (nullable = true)
    private LocalDateTime start_at;

    @Column (nullable = true)
    private LocalDateTime end_at;

    @Column (nullable = false)
    private boolean deleted;

    public void update(String name){
        this.name = name;
    }
}
