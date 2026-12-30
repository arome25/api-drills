package com.example.events;

import com.example.events.model.Event;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class EventRepository {
    private final Map<UUID, Event> events = new ConcurrentHashMap<>();

    public List<Event> getAllEvents() {
        return events.values().stream().toList();
    }

    public Optional<Event> getEventById(UUID id) {
        return Optional.ofNullable(events.get(id));
    }

    public void createEvent(Event event) {
        this.events.put(event.id(), event);
    }
}
