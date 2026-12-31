package com.example.demo.domain;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.example.demo.common.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "users")
@Getter @Setter 
@Builder 
@AllArgsConstructor @NoArgsConstructor 
public class User {
    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 255)
    private String username;

    @Column (nullable = false, length = 255)
    private String password;

    @Column (nullable = false, length = 50)
    private String nickname;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false, length = 20)
    private Role role;

    @Column (nullable = false, updatable = false)
    private LocalDateTime created_at;

    @PrePersist 
    protected void onCreate(){
        if(this.created_at == null){
            this.created_at = LocalDateTime.now();
        }
    }
}
