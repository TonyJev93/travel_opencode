package com.travel.plan.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "plan_items")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EntityListeners(AuditingEntityListener.class)
public class PlanItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "day_plan_id", nullable = false)
    private DayPlan dayPlan;

    @Column(nullable = false)
    private String place;

    @Column(columnDefinition = "TEXT")
    private String note;

    @Column(precision = 10, scale = 2)
    private BigDecimal cost;

    @Column(nullable = false)
    private Integer orderIndex;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @Builder
    public PlanItem(DayPlan dayPlan, String place, String note, BigDecimal cost, Integer orderIndex) {
        this.dayPlan = dayPlan;
        this.place = place;
        this.note = note;
        this.cost = cost;
        this.orderIndex = orderIndex;
    }

    public void update(String place, String note, BigDecimal cost, Integer orderIndex) {
        this.place = place;
        this.note = note;
        this.cost = cost;
        this.orderIndex = orderIndex;
    }

    public boolean belongsToDayPlan(Long dayPlanId) {
        return this.dayPlan.getId().equals(dayPlanId);
    }
}
