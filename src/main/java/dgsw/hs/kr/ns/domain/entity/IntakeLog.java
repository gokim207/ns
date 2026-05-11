package dgsw.hs.kr.ns.domain.entity;

import dgsw.hs.kr.ns.domain.entity.enums.TimeSlot;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Table(name = "intake_log")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IntakeLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplement_id", nullable = false)
    private Supplement supplement;

    @Column(name = "intake_date", nullable = false)
    private LocalDate intakeDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "slot", nullable = false)
    private TimeSlot slot;

    @Column(name = "taken", nullable = false)
    private boolean taken;

    @Column(name = "taken_at")
    private LocalDateTime takenAt;

    @Builder
    private IntakeLog(User user, Supplement supplement, LocalDate intakeDate, TimeSlot slot) {
        this.user = user;
        this.supplement = supplement;
        this.intakeDate = intakeDate;
        this.slot = slot;
        this.taken = true;           // 생성 시점 = 복용 완료
        this.takenAt = LocalDateTime.now();
    }
}
