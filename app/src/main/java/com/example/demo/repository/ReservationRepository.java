package com.example.demo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.domain.Reservation;
import java.util.List;


public interface ReservationRepository extends JpaRepository<Reservation, Long>{

    Page<Reservation> findByDeletedFalse(String username, Pageable pageable);

    @Query("SELECT r FROM Reservation r WHERE r.resource_name = :name")
    List<Reservation> findByResourceName(@Param("name") String name);
}
