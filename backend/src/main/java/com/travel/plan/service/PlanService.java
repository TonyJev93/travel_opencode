package com.travel.plan.service;

import com.travel.plan.domain.entity.DayPlan;
import com.travel.plan.domain.entity.PlanItem;
import com.travel.plan.domain.repository.DayPlanRepository;
import com.travel.plan.domain.repository.PlanItemRepository;
import com.travel.plan.exception.DayPlanNotFoundException;
import com.travel.plan.exception.PlanAccessDeniedException;
import com.travel.plan.exception.PlanItemNotFoundException;
import com.travel.trip.domain.entity.Trip;
import com.travel.trip.exception.TripNotFoundException;
import com.travel.trip.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PlanService {

    private final DayPlanRepository dayPlanRepository;
    private final PlanItemRepository planItemRepository;
    private final TripService tripService;

    @Transactional
    public DayPlan createDayPlan(Long tripId, Long userId, Integer dayNumber, LocalDate date) {
        Trip trip = tripService.getTrip(tripId, userId);

        DayPlan dayPlan = DayPlan.builder()
                .trip(trip)
                .dayNumber(dayNumber)
                .date(date)
                .build();

        return dayPlanRepository.save(dayPlan);
    }

    public List<DayPlan> getDayPlansByTrip(Long tripId, Long userId) {
        tripService.getTrip(tripId, userId);
        return dayPlanRepository.findByTripIdOrderByDayNumberAsc(tripId);
    }

    public DayPlan getDayPlan(Long dayPlanId, Long userId) {
        DayPlan dayPlan = dayPlanRepository.findById(dayPlanId)
                .orElseThrow(() -> new DayPlanNotFoundException(dayPlanId));

        Trip trip = dayPlan.getTrip();
        tripService.getTrip(trip.getId(), userId);

        return dayPlan;
    }

    @Transactional
    public DayPlan updateDayPlan(Long dayPlanId, Long userId, Integer dayNumber, LocalDate date) {
        DayPlan dayPlan = getDayPlan(dayPlanId, userId);
        dayPlan.update(dayNumber, date);
        return dayPlan;
    }

    @Transactional
    public void deleteDayPlan(Long dayPlanId, Long userId) {
        DayPlan dayPlan = getDayPlan(dayPlanId, userId);
        dayPlanRepository.delete(dayPlan);
    }

    @Transactional
    public PlanItem createPlanItem(Long dayPlanId, Long userId, String place, String note, BigDecimal cost, Integer orderIndex) {
        DayPlan dayPlan = getDayPlan(dayPlanId, userId);

        PlanItem planItem = PlanItem.builder()
                .dayPlan(dayPlan)
                .place(place)
                .note(note)
                .cost(cost)
                .orderIndex(orderIndex)
                .build();

        return planItemRepository.save(planItem);
    }

    public List<PlanItem> getPlanItemsByDayPlan(Long dayPlanId, Long userId) {
        getDayPlan(dayPlanId, userId);
        return planItemRepository.findByDayPlanIdOrderByOrderIndexAsc(dayPlanId);
    }

    public PlanItem getPlanItem(Long planItemId, Long userId) {
        PlanItem planItem = planItemRepository.findById(planItemId)
                .orElseThrow(() -> new PlanItemNotFoundException(planItemId));

        DayPlan dayPlan = planItem.getDayPlan();
        getDayPlan(dayPlan.getId(), userId);

        return planItem;
    }

    @Transactional
    public PlanItem updatePlanItem(Long planItemId, Long userId, String place, String note, BigDecimal cost, Integer orderIndex) {
        PlanItem planItem = getPlanItem(planItemId, userId);
        planItem.update(place, note, cost, orderIndex);
        return planItem;
    }

    @Transactional
    public void deletePlanItem(Long planItemId, Long userId) {
        PlanItem planItem = getPlanItem(planItemId, userId);
        planItemRepository.delete(planItem);
    }
}
