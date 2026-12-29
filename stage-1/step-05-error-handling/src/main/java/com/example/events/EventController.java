package com.example.events;

import com.example.events.dto.EventCreationDto;
import com.example.events.dto.EventDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("")
    public ResponseEntity<List<EventDto>> getAllEvents() {
        List<EventDto> events = this.eventService.getAllEvents();
        return ResponseEntity.ok(events);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventDto> getEventById(@Valid @PathVariable UUID id) {
        EventDto eventDto = this.eventService.getEventById(id);
        return ResponseEntity.ok(eventDto);
    }

    @PostMapping("")
    public ResponseEntity<EventDto> createEvent(@Valid @RequestBody EventCreationDto eventCreationDto) throws URISyntaxException {
        EventDto eventDto = this.eventService.createEvent(eventCreationDto);
        URI location = new URI("/api/v1/events/" + eventDto.id());
        return ResponseEntity.created(location).body(eventDto);
    }
}
