package com.example.events.dto;

import java.util.Date;
import java.util.UUID;

public record EventDto(UUID id, String name, String location, Date date, Integer capacity) {}
