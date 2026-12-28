package com.example.gym_classes;

import com.example.gym_classes.model.GymClass;
import org.springframework.stereotype.Repository;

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

    public void createGymClass(GymClass gymClass) {
        map.put(gymClass.id(), gymClass);
    }
}
