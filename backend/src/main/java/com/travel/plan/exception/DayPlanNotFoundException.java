package com.travel.plan.exception;

public class DayPlanNotFoundException extends RuntimeException {
    public DayPlanNotFoundException(Long dayPlanId) {
        super("Day plan not found: " + dayPlanId);
    }
}
