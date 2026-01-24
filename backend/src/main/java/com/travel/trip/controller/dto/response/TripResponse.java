package com.travel.trip.controller.dto.response;

import com.travel.trip.domain.TripStatus;
import com.travel.trip.domain.entity.Trip;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TripResponse(
        Long id,
        String title,
        String description,
        LocalDate startDate,
        LocalDate endDate,
        TripStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static TripResponse from(Trip trip) {
        return new TripResponse(
                trip.getId(),
                trip.getTitle(),
                trip.getDescription(),
                trip.getStartDate(),
                trip.getEndDate(),
                trip.getStatus(),
                trip.getCreatedAt(),
                trip.getUpdatedAt()
        );
    }
}
