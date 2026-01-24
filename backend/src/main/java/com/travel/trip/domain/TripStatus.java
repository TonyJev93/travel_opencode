package com.travel.trip.domain;

public enum TripStatus {
    PLANNED("계획 중"),
    ONGOING("여행 중"),
    DONE("완료");

    private final String description;

    TripStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
