package com.travel.plan.controller.dto.request;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record UpdateDayPlanRequest(
        @NotNull(message = "Day number is required")
        Integer dayNumber,

        @NotNull(message = "Date is required")
        LocalDate date
) {
}
