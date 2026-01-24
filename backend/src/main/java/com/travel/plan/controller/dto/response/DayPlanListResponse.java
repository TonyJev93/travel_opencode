package com.travel.plan.controller.dto.response;

import com.travel.plan.domain.entity.DayPlan;

import java.util.List;

public record DayPlanListResponse(
        List<DayPlanResponse> dayPlans,
        int count
) {
    public static DayPlanListResponse from(List<DayPlan> dayPlans) {
        List<DayPlanResponse> dayPlanResponses = dayPlans.stream()
                .map(DayPlanResponse::from)
                .toList();
        return new DayPlanListResponse(dayPlanResponses, dayPlanResponses.size());
    }
}
