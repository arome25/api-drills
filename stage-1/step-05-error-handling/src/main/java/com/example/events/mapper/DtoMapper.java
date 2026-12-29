package com.example.events.mapper;

import com.example.events.dto.EventCreationDto;
import com.example.events.dto.EventDto;
import com.example.events.model.Event;

import java.time.Instant;
import java.util.UUID;

public class DtoMapper {
    public static EventDto toDto(Event event) {
        return new EventDto(event.id(), event.name(), event.location(), event.date(), event.capacity());
    }

    public static Event toEvent(EventCreationDto eventCreationDto, UUID id, Instant createdAt) {
        return new Event(id, eventCreationDto.name(), eventCreationDto.location(), eventCreationDto.date(), eventCreationDto.capacity(), createdAt);
    }
}
