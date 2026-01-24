package com.travel.plan.domain.repository;

import com.travel.plan.domain.entity.DayPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DayPlanRepository extends JpaRepository<DayPlan, Long> {

    List<DayPlan> findByTripIdOrderByDayNumberAsc(Long tripId);

    List<DayPlan> findByTripId(Long tripId);
}
