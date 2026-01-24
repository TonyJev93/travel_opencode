package com.travel.plan.controller;

import com.travel.auth.domain.entity.User;
import com.travel.auth.domain.repository.UserRepository;
import com.travel.plan.controller.dto.request.CreateDayPlanRequest;
import com.travel.plan.controller.dto.request.CreatePlanItemRequest;
import com.travel.plan.controller.dto.request.UpdateDayPlanRequest;
import com.travel.plan.controller.dto.request.UpdatePlanItemRequest;
import com.travel.plan.controller.dto.response.DayPlanListResponse;
import com.travel.plan.controller.dto.response.DayPlanResponse;
import com.travel.plan.controller.dto.response.PlanItemListResponse;
import com.travel.plan.controller.dto.response.PlanItemResponse;
import com.travel.plan.domain.entity.DayPlan;
import com.travel.plan.domain.entity.PlanItem;
import com.travel.plan.service.PlanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PlanController {

    private final PlanService planService;
    private final UserRepository userRepository;

    @PostMapping("/trips/{tripId}/plans")
    public ResponseEntity<DayPlanResponse> createDayPlan(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long tripId,
            @Valid @RequestBody CreateDayPlanRequest request
    ) {
        User user = getUserFromUserDetails(userDetails);
        DayPlan dayPlan = planService.createDayPlan(
                tripId,
                user.getId(),
                request.dayNumber(),
                request.date()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(DayPlanResponse.from(dayPlan));
    }

    @GetMapping("/trips/{tripId}/plans")
    public ResponseEntity<DayPlanListResponse> getDayPlans(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long tripId
    ) {
        User user = getUserFromUserDetails(userDetails);
        List<DayPlan> dayPlans = planService.getDayPlansByTrip(tripId, user.getId());
        return ResponseEntity.ok(DayPlanListResponse.from(dayPlans));
    }

    @GetMapping("/plans/{planId}")
    public ResponseEntity<DayPlanResponse> getDayPlan(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long planId
    ) {
        User user = getUserFromUserDetails(userDetails);
        DayPlan dayPlan = planService.getDayPlan(planId, user.getId());
        return ResponseEntity.ok(DayPlanResponse.from(dayPlan));
    }

    @PutMapping("/plans/{planId}")
    public ResponseEntity<DayPlanResponse> updateDayPlan(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long planId,
            @Valid @RequestBody UpdateDayPlanRequest request
    ) {
        User user = getUserFromUserDetails(userDetails);
        DayPlan dayPlan = planService.updateDayPlan(
                planId,
                user.getId(),
                request.dayNumber(),
                request.date()
        );
        return ResponseEntity.ok(DayPlanResponse.from(dayPlan));
    }

    @DeleteMapping("/plans/{planId}")
    public ResponseEntity<Void> deleteDayPlan(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long planId
    ) {
        User user = getUserFromUserDetails(userDetails);
        planService.deleteDayPlan(planId, user.getId());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/plans/{planId}/items")
    public ResponseEntity<PlanItemResponse> createPlanItem(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long planId,
            @Valid @RequestBody CreatePlanItemRequest request
    ) {
        User user = getUserFromUserDetails(userDetails);
        PlanItem planItem = planService.createPlanItem(
                planId,
                user.getId(),
                request.place(),
                request.note(),
                request.cost(),
                request.orderIndex()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(PlanItemResponse.from(planItem));
    }

    @GetMapping("/plans/{planId}/items")
    public ResponseEntity<PlanItemListResponse> getPlanItems(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long planId
    ) {
        User user = getUserFromUserDetails(userDetails);
        List<PlanItem> planItems = planService.getPlanItemsByDayPlan(planId, user.getId());
        return ResponseEntity.ok(PlanItemListResponse.from(planItems));
    }

    @GetMapping("/items/{itemId}")
    public ResponseEntity<PlanItemResponse> getPlanItem(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long itemId
    ) {
        User user = getUserFromUserDetails(userDetails);
        PlanItem planItem = planService.getPlanItem(itemId, user.getId());
        return ResponseEntity.ok(PlanItemResponse.from(planItem));
    }

    @PutMapping("/items/{itemId}")
    public ResponseEntity<PlanItemResponse> updatePlanItem(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long itemId,
            @Valid @RequestBody UpdatePlanItemRequest request
    ) {
        User user = getUserFromUserDetails(userDetails);
        PlanItem planItem = planService.updatePlanItem(
                itemId,
                user.getId(),
                request.place(),
                request.note(),
                request.cost(),
                request.orderIndex()
        );
        return ResponseEntity.ok(PlanItemResponse.from(planItem));
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<Void> deletePlanItem(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long itemId
    ) {
        User user = getUserFromUserDetails(userDetails);
        planService.deletePlanItem(itemId, user.getId());
        return ResponseEntity.noContent().build();
    }

    private User getUserFromUserDetails(UserDetails userDetails) {
        return userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new IllegalStateException("User not found"));
    }
}
