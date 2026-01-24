package com.travel.plan.controller.dto.response;

import com.travel.plan.domain.entity.DayPlan;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record DayPlanResponse(
        Long id,
        Long tripId,
        Integer dayNumber,
        LocalDate date,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static DayPlanResponse from(DayPlan dayPlan) {
        return new DayPlanResponse(
                dayPlan.getId(),
                dayPlan.getTrip().getId(),
                dayPlan.getDayNumber(),
                dayPlan.getDate(),
                dayPlan.getCreatedAt(),
                dayPlan.getUpdatedAt()
        );
    }
}
