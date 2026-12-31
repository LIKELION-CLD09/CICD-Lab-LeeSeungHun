package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.common.ApiResponse;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.ResourceCreateRequest;
import com.example.demo.dto.ResourceListItem;
import com.example.demo.dto.ResourceUpdateRequest;
import com.example.demo.dto.RoomCreateRequest;
import com.example.demo.dto.RoomListItem;
import com.example.demo.dto.RoomUpdateRequest;
import com.example.demo.service.ResourceService;
import com.example.demo.service.RoomService;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController 
@RequiredArgsConstructor 
@RequestMapping ("/api/admin")
public class AdminController {

    private final ResourceService resourceService;

    @GetMapping("/home")
    public ApiResponse<Long> adminHome(@AuthenticationPrincipal UserDetails user) {
        return ApiResponse.ok(null);
    }

    @GetMapping("/resources")
    public ResponseEntity<PageResponse<ResourceListItem>> list(
                                @PageableDefault (size=10, sort = "id", direction = Sort.Direction.DESC)
                                Pageable pageable) {
        
        return ResponseEntity.ok(resourceService.list(pageable));
    }

    @PostMapping("/resources")
    public ResponseEntity<Long> create(@Valid @RequestBody ResourceCreateRequest req
    ) {        
        return ResponseEntity.ok(resourceService.create(req));
    }

    @PutMapping("/resources/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, 
                                    @Valid @RequestBody ResourceUpdateRequest req) {        
        
        resourceService.update(id, req);
        return ResponseEntity.ok(null);
    }
    
    @DeleteMapping ("/resources/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        resourceService.delete(id);
        return ResponseEntity.ok(null);
    }
}
