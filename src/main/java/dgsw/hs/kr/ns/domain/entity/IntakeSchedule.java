package dgsw.hs.kr.ns.domain.entity;

import dgsw.hs.kr.ns.domain.entity.enums.TimeSlot;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "intake_schedule")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IntakeSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplement_id", nullable = false)
    private Supplement supplement;

    @Enumerated(EnumType.STRING)
    @Column(name = "slot", nullable = false)
    private TimeSlot slot;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @Builder
    private IntakeSchedule(Supplement supplement, TimeSlot slot) {
        this.supplement = supplement;
        this.slot = slot;
    }
}
