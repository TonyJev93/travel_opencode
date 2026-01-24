package com.travel.plan.exception;

public class PlanAccessDeniedException extends RuntimeException {
    public PlanAccessDeniedException(Long resourceId, Long userId) {
        super("User " + userId + " does not have access to plan resource: " + resourceId);
    }
}
