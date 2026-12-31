package com.example.demo.dto;

import java.time.LocalDateTime;
import com.example.demo.domain.Room;
import lombok.Getter;


@Getter
public class RoomListItem {
    private final Long id;
    private final String name;
    private final Long borrower_id;
    private final LocalDateTime start_at;
    private final LocalDateTime end_at;

    public RoomListItem(Room r){
        this.id = r.getId();
        this.name = r.getName();
        this.borrower_id = r.getBorrower_id();
        this.start_at = r.getStart_at();
        this.end_at = r.getEnd_at();
    }
}
