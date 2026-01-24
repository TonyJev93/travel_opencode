package com.travel.plan.controller.dto.response;

import com.travel.plan.domain.entity.PlanItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PlanItemResponse(
        Long id,
        Long dayPlanId,
        String place,
        String note,
        BigDecimal cost,
        Integer orderIndex,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static PlanItemResponse from(PlanItem planItem) {
        return new PlanItemResponse(
                planItem.getId(),
                planItem.getDayPlan().getId(),
                planItem.getPlace(),
                planItem.getNote(),
                planItem.getCost(),
                planItem.getOrderIndex(),
                planItem.getCreatedAt(),
                planItem.getUpdatedAt()
        );
    }
}
