package com.example.demo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.domain.Room;

public interface RoomRepository extends JpaRepository<Room, Long>{
    Page<Room> findByDeletedFalse(Pageable pageable);
} 