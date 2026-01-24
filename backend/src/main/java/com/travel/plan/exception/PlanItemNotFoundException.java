package com.travel.plan.exception;

public class PlanItemNotFoundException extends RuntimeException {
    public PlanItemNotFoundException(Long planItemId) {
        super("Plan item not found: " + planItemId);
    }
}
