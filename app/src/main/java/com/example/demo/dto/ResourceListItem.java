package com.example.demo.dto;

import java.time.LocalDateTime;

import com.example.demo.common.Type;
import com.example.demo.domain.Resource;
import com.example.demo.domain.Room;
import lombok.Getter;


@Getter
public class ResourceListItem {
    private final Long id;
    private final String name;
    private final Type type;

    public ResourceListItem(Resource rsc){
        this.id = rsc.getId();
        this.name = rsc.getName();
        this.type = rsc.getType();
    }
}
