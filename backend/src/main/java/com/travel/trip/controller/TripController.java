package com.travel.trip.controller;

import com.travel.auth.domain.entity.User;
import com.travel.auth.domain.repository.UserRepository;
import com.travel.trip.controller.dto.request.CreateTripRequest;
import com.travel.trip.controller.dto.request.UpdateTripRequest;
import com.travel.trip.controller.dto.response.TripListResponse;
import com.travel.trip.controller.dto.response.TripResponse;
import com.travel.trip.domain.TripStatus;
import com.travel.trip.domain.entity.Trip;
import com.travel.trip.service.TripService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
@RequiredArgsConstructor
public class TripController {

    private final TripService tripService;
    private final UserRepository userRepository;

    @PostMapping
    public ResponseEntity<TripResponse> createTrip(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody CreateTripRequest request
    ) {
        User user = getUserFromUserDetails(userDetails);
        Trip trip = tripService.createTrip(user.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(TripResponse.from(trip));
    }

    @GetMapping
    public ResponseEntity<TripListResponse> getTrips(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(required = false) TripStatus status
    ) {
        User user = getUserFromUserDetails(userDetails);
        List<Trip> trips = status != null
                ? tripService.getTripsByUserAndStatus(user.getId(), status)
                : tripService.getTripsByUser(user.getId());

        return ResponseEntity.ok(TripListResponse.from(trips));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TripResponse> getTrip(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id
    ) {
        User user = getUserFromUserDetails(userDetails);
        Trip trip = tripService.getTrip(id, user.getId());
        return ResponseEntity.ok(TripResponse.from(trip));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TripResponse> updateTrip(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id,
            @Valid @RequestBody UpdateTripRequest request
    ) {
        User user = getUserFromUserDetails(userDetails);
        Trip trip = tripService.updateTrip(id, user.getId(), request);
        return ResponseEntity.ok(TripResponse.from(trip));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrip(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id
    ) {
        User user = getUserFromUserDetails(userDetails);
        tripService.deleteTrip(id, user.getId());
        return ResponseEntity.noContent().build();
    }

    private User getUserFromUserDetails(UserDetails userDetails) {
        return userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new IllegalStateException("User not found"));
    }
}
