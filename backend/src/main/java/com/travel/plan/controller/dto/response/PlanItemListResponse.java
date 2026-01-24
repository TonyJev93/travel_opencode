package com.travel.plan.controller.dto.response;

import com.travel.plan.domain.entity.PlanItem;

import java.util.List;

public record PlanItemListResponse(
        List<PlanItemResponse> planItems,
        int count
) {
    public static PlanItemListResponse from(List<PlanItem> planItems) {
        List<PlanItemResponse> planItemResponses = planItems.stream()
                .map(PlanItemResponse::from)
                .toList();
        return new PlanItemListResponse(planItemResponses, planItemResponses.size());
    }
}
