package com.travel.plan.controller.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record UpdatePlanItemRequest(
        @NotBlank(message = "Place is required")
        String place,

        String note,

        BigDecimal cost,

        @NotNull(message = "Order index is required")
        Integer orderIndex
) {
}
