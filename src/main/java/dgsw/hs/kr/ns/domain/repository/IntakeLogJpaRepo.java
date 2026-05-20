package dgsw.hs.kr.ns.domain.repository;

import dgsw.hs.kr.ns.domain.entity.IntakeLog;
import dgsw.hs.kr.ns.domain.entity.Supplement;
import dgsw.hs.kr.ns.domain.entity.User;
import dgsw.hs.kr.ns.domain.entity.enums.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IntakeLogJpaRepo extends JpaRepository<IntakeLog, Long> {
    boolean existsByUserAndSupplementAndIntakeDateAndSlot(
            User user,
            Supplement supplement,
            LocalDate intakeDate,
            TimeSlot slot
    );

    List<IntakeLog> findByUserAndIntakeDate(User user, LocalDate intakeDate);
}
