package com.travel.trip.domain.repository;

import com.travel.trip.domain.TripStatus;
import com.travel.trip.domain.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<Trip> findByUserIdAndStatusOrderByCreatedAtDesc(Long userId, TripStatus status);
}
