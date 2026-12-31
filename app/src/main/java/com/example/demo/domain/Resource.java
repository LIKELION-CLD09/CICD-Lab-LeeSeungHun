package com.example.demo.domain;

import java.time.LocalDateTime;

import com.example.demo.common.Type;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table (name = "resources")
@Getter @Setter 
@Builder 
@AllArgsConstructor @NoArgsConstructor 
public class Resource {
    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 255)
    private String name;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false, length = 20)
    private Type type;

    // @Column (nullable = true)
    // private String borrower;
    
    // @Column (nullable = false)
    // private boolean can_borrow;

    // @Column (nullable = true)
    // private LocalDateTime start_at;

    // @Column (nullable = true)
    // private LocalDateTime end_at;

    @Column (nullable = false)
    private boolean deleted;

    public void update(String name){
        this.name = name;
    }
}

