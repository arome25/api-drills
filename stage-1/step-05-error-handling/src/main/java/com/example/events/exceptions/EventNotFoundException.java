package com.example.events.exceptions;

import java.util.UUID;

public class EventNotFoundException extends RuntimeException {

    public EventNotFoundException(UUID id) {
        super("No such event with id: " + id.toString());
    }
}
