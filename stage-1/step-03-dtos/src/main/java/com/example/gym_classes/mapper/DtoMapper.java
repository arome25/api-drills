package com.example.gym_classes.mapper;

import com.example.gym_classes.model.GymClass;
import com.example.gym_classes.dto.GymClassCreationDTO;
import com.example.gym_classes.dto.GymClassDTO;

import java.time.Instant;
import java.util.UUID;

public class DtoMapper {
    // from gymClass to GymClassDto
    public static GymClassDTO toGymClassDto(GymClass gymClass) {
        if (gymClass == null) {
            return null;
        }
        return new GymClassDTO(gymClass.id(), gymClass.name(), gymClass.instructor(), gymClass.capacity());
    }

    // from GymClassDto to gymClass
//    public static GymClass toGymClass(GymClassDTO gymClassDTO, UUID id, Instant createdAt) {
//        return new GymClass(id, gymClassDTO.name(), gymClassDTO.instructor(), gymClassDTO.capacity(), createdAt);
//    }

    // from gymClass to GymClassCreationDto
//    public static GymClassCreationDTO toGymClassCreationDto(GymClass gymClass) {
//        if (gymClass == null) {
//            return null;
//        }
//        return new GymClassCreationDTO(gymClass.name(), gymClass.instructor(), gymClass.capacity());
//    }

    // from GymClassCreationDto to gymClass
    public static GymClass toGymClass(GymClassCreationDTO gymClassCreationDTO, UUID id, Instant createdAt) {
        return new GymClass(id, gymClassCreationDTO.name(), gymClassCreationDTO.instructor(), gymClassCreationDTO.capacity(), createdAt);
    }

}
