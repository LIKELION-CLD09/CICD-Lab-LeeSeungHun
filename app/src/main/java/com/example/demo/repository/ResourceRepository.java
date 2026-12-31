package com.example.demo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.domain.Resource;
import com.example.demo.domain.Room;
import java.util.List;
import java.util.Optional;


public interface ResourceRepository extends JpaRepository<Resource, Long>{
    Page<Resource> findByDeletedFalse(Pageable pageable);
    Optional<Resource> findByName(String name);
} 