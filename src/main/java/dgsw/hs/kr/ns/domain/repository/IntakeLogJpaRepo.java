package dgsw.hs.kr.ns.domain.repository;

import dgsw.hs.kr.ns.domain.entity.IntakeLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IntakeLogJpaRepo extends JpaRepository<IntakeLog, Long> {
}
