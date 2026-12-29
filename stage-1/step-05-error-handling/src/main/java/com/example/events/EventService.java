package com.example.events;

import com.example.events.dto.EventCreationDto;
import com.example.events.dto.EventDto;
import com.example.events.exceptions.EventNotFoundException;
import com.example.events.mapper.DtoMapper;
import com.example.events.model.Event;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<EventDto> getAllEvents() {
        List<Event> events = this.eventRepository.getAllEvents();
        return events.stream().map(DtoMapper::toDto).toList();
    }

    public EventDto getEventById(UUID id) {
        Optional<Event> optionalEvent = this.eventRepository.getEventById(id);
        if (optionalEvent.isEmpty()) {
            throw new EventNotFoundException(id);
        }
        return optionalEvent.map(DtoMapper::toDto).get();
    }

    public EventDto createEvent(EventCreationDto eventCreationDto) {
        UUID id = UUID.randomUUID();
        Instant createdAt = Instant.now();
        Event createdEvent = DtoMapper.toEvent(eventCreationDto, id, createdAt);
        this.eventRepository.createEvent(createdEvent);
        return DtoMapper.toDto(createdEvent);
    }
}
