package com.travel.trip.exception;

public class TripAccessDeniedException extends RuntimeException {

    public TripAccessDeniedException(Long tripId, Long userId) {
        super("User " + userId + " is not authorized to access trip " + tripId);
    }
}
