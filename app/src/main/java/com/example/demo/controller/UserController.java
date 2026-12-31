package com.example.demo.controller;

import com.example.demo.repository.ReservationRepository;
import com.example.demo.repository.ResourceRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.common.ApiResponse;
import com.example.demo.domain.Reservation;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.ReservationListItem;
import com.example.demo.dto.ReserveCreateRequest;
import com.example.demo.service.ResourceService;
import com.example.demo.service.ReservationService;


import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
@RequestMapping ("/api")
@RequiredArgsConstructor 
public class UserController {
    
    private final ReservationService reservationService;

    @GetMapping("/home")
    public ResponseEntity<Long> home(@AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(null);
    }

    @GetMapping("/my-reserve")
    public ResponseEntity<PageResponse<ReservationListItem>> list(
                                @AuthenticationPrincipal UserDetails user,
                                @PageableDefault (size=10, sort = "id", direction = Sort.Direction.DESC)
                                Pageable pageable) {

        return ResponseEntity.ok(reservationService.list(user, pageable));
    }
    
    
    @PostMapping("/reserve")
    public ResponseEntity<Long> create_reserve(@AuthenticationPrincipal UserDetails user,
        @Valid @RequestBody ReserveCreateRequest req) {
        
        return ResponseEntity.ok(reservationService.create_reserve(user, req));
    }
    
    @DeleteMapping ("/reserve/{id}")
    public ResponseEntity<Void> delete_reserve(@PathVariable Long id,
                                            @AuthenticationPrincipal UserDetails user){

        reservationService.delete_reserve(id, user);                                      
        return ResponseEntity.ok(null);
    }
}
