package com.example.demo.service;

import javax.naming.AuthenticationException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.demo.common.exception.NotFoundException;
import com.example.demo.domain.Reservation;
import com.example.demo.domain.Resource;
import com.example.demo.domain.Room;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.ReserveCreateRequest;
import com.example.demo.dto.ResourceCreateRequest;
import com.example.demo.dto.ResourceListItem;
import com.example.demo.dto.ResourceUpdateRequest;
import com.example.demo.dto.RoomCreateRequest;
import com.example.demo.dto.RoomListItem;
import com.example.demo.dto.RoomUpdateRequest;
import com.example.demo.repository.ReservationRepository;
import com.example.demo.repository.ResourceRepository;
import com.example.demo.repository.RoomRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class ResourceService {
    
    private final ResourceRepository resourceRepository;

    @Transactional 
    public PageResponse<ResourceListItem> list(Pageable pageable){
        
        Page<Resource> page = resourceRepository.findAll(pageable);

        return new PageResponse<>(page, ResourceListItem::new);
    }

    @Transactional 
    public Long create(ResourceCreateRequest req){

        Resource rsc = Resource.builder()
                    .name(req.getName())
                    .type(req.getType())
                    .deleted(false)
                    .build();

        return resourceRepository.save(rsc).getId();
    }

    @Transactional 
    public void update(Long id, ResourceUpdateRequest req){
        
        Resource rsc = findActive(id);

        rsc.update(req.getName());
    }

    @Transactional 
    public void delete(Long id){

        Resource rsc = findActive(id);
        rsc.setDeleted(true);
    }

    private Resource findActive(Long id){
        Resource rsc = resourceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("방을 찾을 수 없습니다."));
        if(rsc.isDeleted()) throw new NotFoundException("삭제된 게시물입니다.");

        return rsc;
    }
}
