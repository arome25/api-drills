package com.example.gym_classes;

import com.example.gym_classes.model.GymClass;
import com.example.gym_classes.dto.GymClassCreationDTO;
import com.example.gym_classes.mapper.DtoMapper;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.*;

@Repository
public class GymClassRepository {
    private final Map<UUID, GymClass> map = new HashMap<>();

    public Optional<GymClass> getGymClassById(UUID id) {
        GymClass gymClass = map.get(id);
        return Optional.ofNullable(gymClass);
    }

    public List<GymClass> getAllGymClasses() {
        return map.values()
                .stream()
                .toList();
    }

    public GymClass createGymClass(GymClassCreationDTO gymClassCreationDTO) {
        UUID id = UUID.randomUUID();
        Instant createdAt = Instant.now();
        GymClass gymClass = DtoMapper.toGymClass(gymClassCreationDTO, id, createdAt);
        map.put(id, gymClass);
        return gymClass;
    }
}
