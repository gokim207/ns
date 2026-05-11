package dgsw.hs.kr.ns.domain.repository;

import dgsw.hs.kr.ns.domain.entity.IntakeSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IntakeScheduleJpaRepo extends JpaRepository<IntakeSchedule, Long> {
}
