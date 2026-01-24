package com.travel.plan.domain.repository;

import com.travel.plan.domain.entity.PlanItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanItemRepository extends JpaRepository<PlanItem, Long> {

    List<PlanItem> findByDayPlanIdOrderByOrderIndexAsc(Long dayPlanId);

    List<PlanItem> findByDayPlanId(Long dayPlanId);
}
