package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.demo.common.exception.BadRequestException;
import com.example.demo.common.exception.ConflictException;
import com.example.demo.common.exception.ForbiddenException;
import com.example.demo.common.exception.NotFoundException;
import com.example.demo.domain.Reservation;
import com.example.demo.domain.Resource;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.ReservationListItem;
import com.example.demo.dto.ReserveCreateRequest;
import com.example.demo.dto.ResourceListItem;
import com.example.demo.repository.ReservationRepository;
import com.example.demo.repository.ResourceRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class ReservationService {

    private final ResourceRepository resourceRepository;
    private final ReservationRepository reservationRepository;

    @Transactional 
    public PageResponse<ReservationListItem> list(UserDetails user, Pageable pageable){
        
        Page<Reservation> page = reservationRepository.findByDeletedFalse(user.getUsername(), pageable);
        
        return new PageResponse<>(page, ReservationListItem::new);
    }

    @Transactional 
    public Long create_reserve(UserDetails user, ReserveCreateRequest req){
        
        LocalDateTime start_at2 = req.getStart_at();
        LocalDateTime end_at2 = req.getEnd_at();

        if(start_at2.isAfter(end_at2) || start_at2.isEqual(end_at2)){
            throw new BadRequestException("예약 시간에 문제가 있습니다.");
        }

        List<Reservation> rlist = reservationRepository.findByResourceName(req.getRsc_name());

        for(Reservation r : rlist){
            LocalDateTime start_at1 = r.getStart_at();
            LocalDateTime end_at1 = r.getEnd_at();

            if(start_at1.isBefore(end_at2) && end_at1.isAfter(end_at2)){
                throw new ConflictException("예약 시간에 충돌이 일어났습니다");
            }
        }

        Resource rsc = resourceRepository.findByName(req.getRsc_name())
                .orElseThrow(() -> new NotFoundException("없는 리소스입니다."));

        if(rsc.isDeleted()) throw new NotFoundException("삭제되었습니다.");


        Reservation rsv = Reservation.builder()
                            .reserver(user.getUsername())
                            .resource_name(req.getRsc_name())
                            .start_at(req.getStart_at())
                            .end_at(req.getEnd_at())
                            .deleted(false)
                            .build();
        
        return reservationRepository.save(rsv).getId();
    }

    @Transactional 
    public void delete_reserve(Long id, UserDetails user){

        Reservation rsv = findActive(id);

        if(user.getUsername() != rsv.getReserver()){
            throw new ForbiddenException("자신의 예약만 삭제 가능합니다.");
        }

        rsv.setDeleted(true);
    }

    private Reservation findActive(Long id){
        Reservation rsv = reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("예약을 찾을 수 없습니다."));
        if(rsv.isDeleted()) throw new NotFoundException("삭제된 예약입니다.");

        return rsv;
    }
}
