package com.travel.trip.controller.dto.request;

import com.travel.trip.domain.TripStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record UpdateTripRequest(
        @NotBlank(message = "Title is required")
        String title,

        String description,

        @NotNull(message = "Start date is required")
        LocalDate startDate,

        @NotNull(message = "End date is required")
        LocalDate endDate,

        @NotNull(message = "Status is required")
        TripStatus status
) {
}
