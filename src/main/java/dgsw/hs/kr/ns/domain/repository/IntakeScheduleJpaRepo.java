package dgsw.hs.kr.ns.domain.repository;

import dgsw.hs.kr.ns.domain.entity.IntakeSchedule;
import dgsw.hs.kr.ns.domain.entity.enums.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IntakeScheduleJpaRepo extends JpaRepository<IntakeSchedule, Long> {
    void deleteBySupplementId(Long supplementId);

    @Query("""
        SELECT s FROM IntakeSchedule s
        JOIN FETCH s.supplement sup
        JOIN FETCH sup.user u
        WHERE u.id = :userId
        AND s.slot = :slot
        """)
    List<IntakeSchedule> findByUserIdAndSlot(
            @Param("userId") Long userId,
            @Param("slot") TimeSlot slot
    );
}
