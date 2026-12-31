package com.example.demo.service;

import javax.naming.AuthenticationException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.demo.common.exception.NotFoundException;
import com.example.demo.domain.Room;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.RoomCreateRequest;
import com.example.demo.dto.RoomListItem;
import com.example.demo.dto.RoomUpdateRequest;
import com.example.demo.repository.RoomRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class RoomService {
    
    private final RoomRepository roomRepository;

    @Transactional 
    public PageResponse<RoomListItem> list(Pageable pageable){
        
        Page<Room> page = roomRepository.findByDeletedFalse(pageable);

        return new PageResponse<>(page, RoomListItem::new);
    }

    @Transactional 
    public Long create(RoomCreateRequest req){

        Room room = Room.builder()
                    .name(req.getName())
                    .borrower_id(null)
                    .can_borrow(true)
                    .start_at(null)
                    .end_at(null)
                    .deleted(false)
                    .build();

        return roomRepository.save(room).getId();
    }

    @Transactional 
    public void update(Long id, RoomUpdateRequest req){
        
        Room room = findActive(id);

        room.update(req.getName());
    }

    @Transactional 
    public void delete(Long id){

        Room room = findActive(id);
        room.setDeleted(true);
    }

    private Room findActive(Long id){
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("방을 찾을 수 없습니다."));
        if(room.isDeleted()) throw new NotFoundException("삭제된 게시물입니다.");

        return room;
    }
}
