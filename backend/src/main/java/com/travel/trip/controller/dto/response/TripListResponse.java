package com.travel.trip.controller.dto.response;

import com.travel.trip.domain.entity.Trip;

import java.util.List;

public record TripListResponse(
        List<TripResponse> trips,
        int count
) {
    public static TripListResponse from(List<Trip> trips) {
        List<TripResponse> tripResponses = trips.stream()
                .map(TripResponse::from)
                .toList();
        return new TripListResponse(tripResponses, tripResponses.size());
    }
}
