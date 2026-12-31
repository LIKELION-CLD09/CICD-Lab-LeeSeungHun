package com.example.demo.dto;

import java.time.LocalDateTime;

import com.example.demo.common.Type;
import com.example.demo.domain.Reservation;
import com.example.demo.domain.Resource;
import com.example.demo.domain.Room;
import lombok.Getter;


@Getter
public class ReservationListItem {

    private String rsc_name;
    private Type type;
    private LocalDateTime start_at;
    private LocalDateTime end_at;

    public ReservationListItem(Reservation rsv){
        this.rsc_name = rsv.getResource_name();
        this.start_at = rsv.getStart_at();
        this.end_at = rsv.getEnd_at();
    }
}
