package com.travel.trip.service;

import com.travel.auth.domain.entity.User;
import com.travel.auth.domain.repository.UserRepository;
import com.travel.trip.controller.dto.request.CreateTripRequest;
import com.travel.trip.controller.dto.request.UpdateTripRequest;
import com.travel.trip.domain.TripStatus;
import com.travel.trip.domain.entity.Trip;
import com.travel.trip.domain.repository.TripRepository;
import com.travel.trip.exception.TripAccessDeniedException;
import com.travel.trip.exception.TripNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TripService {

    private final TripRepository tripRepository;
    private final UserRepository userRepository;

    @Transactional
    public Trip createTrip(Long userId, CreateTripRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        Trip trip = Trip.builder()
                .user(user)
                .title(request.title())
                .description(request.description())
                .startDate(request.startDate())
                .endDate(request.endDate())
                .status(request.status() != null ? request.status() : TripStatus.PLANNED)
                .build();

        return tripRepository.save(trip);
    }

    public List<Trip> getTripsByUser(Long userId) {
        return tripRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public List<Trip> getTripsByUserAndStatus(Long userId, TripStatus status) {
        return tripRepository.findByUserIdAndStatusOrderByCreatedAtDesc(userId, status);
    }

    public Trip getTrip(Long tripId, Long userId) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new TripNotFoundException(tripId));

        validateOwnership(trip, userId);
        return trip;
    }

    @Transactional
    public Trip updateTrip(Long tripId, Long userId, UpdateTripRequest request) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new TripNotFoundException(tripId));

        validateOwnership(trip, userId);

        trip.update(
                request.title(),
                request.description(),
                request.startDate(),
                request.endDate(),
                request.status()
        );

        return trip;
    }

    @Transactional
    public void deleteTrip(Long tripId, Long userId) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new TripNotFoundException(tripId));

        validateOwnership(trip, userId);
        tripRepository.delete(trip);
    }

    private void validateOwnership(Trip trip, Long userId) {
        if (!trip.isOwnedBy(userId)) {
            throw new TripAccessDeniedException(trip.getId(), userId);
        }
    }
}
