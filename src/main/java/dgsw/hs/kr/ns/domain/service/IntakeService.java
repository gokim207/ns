package dgsw.hs.kr.ns.domain.service;

import dgsw.hs.kr.ns.domain.dto.request.IntakeCheckRequest;
import dgsw.hs.kr.ns.domain.dto.response.IntakeCheckResponse;
import dgsw.hs.kr.ns.domain.dto.response.TodayIntakeResponse;
import dgsw.hs.kr.ns.domain.entity.IntakeLog;
import dgsw.hs.kr.ns.domain.entity.IntakeSchedule;
import dgsw.hs.kr.ns.domain.entity.Supplement;
import dgsw.hs.kr.ns.domain.entity.User;
import dgsw.hs.kr.ns.domain.entity.enums.TimeSlot;
import dgsw.hs.kr.ns.domain.repository.IntakeLogJpaRepo;
import dgsw.hs.kr.ns.domain.repository.IntakeScheduleJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class IntakeService {

    private final IntakeLogJpaRepo intakeLogRepository;
    private final IntakeScheduleJpaRepo intakeScheduleRepository;
    private final SupplementService supplementService;
    private final UserService userService;

    // 오늘의 복용 리스트 조회
    public List<TodayIntakeResponse> getTodayIntakeList(String email, TimeSlot slot) {
        User user = userService.findByEmail(email);
        LocalDate today = LocalDate.now();

        List<IntakeSchedule> schedules =
                intakeScheduleRepository.findByUserIdAndSlot(user.getId(), slot);

        return schedules.stream()
                .map(schedule -> {
                    boolean taken = intakeLogRepository.existsByUserAndSupplementAndIntakeDateAndSlot(
                            user, schedule.getSupplement(), today, slot
                    );
                    return TodayIntakeResponse.of(schedule.getSupplement(), slot, taken);
                })
                .toList();
    }

    // 복용 체크
    @Transactional
    public IntakeCheckResponse checkIntake(String email, IntakeCheckRequest request) {
        User user = userService.findByEmail(email);
        Supplement supplement = supplementService.getSupplementOrThrow(request.getSupplementId(), user);
        LocalDate today = LocalDate.now();

        if (intakeLogRepository.existsByUserAndSupplementAndIntakeDateAndSlot(
                user, supplement, today, request.getSlot())) {
            throw new IllegalStateException("이미 복용 처리된 영양제입니다.");
        }

        supplement.deductStock();

        IntakeLog log = IntakeLog.builder()
                .user(user)
                .supplement(supplement)
                .intakeDate(today)
                .slot(request.getSlot())
                .build();

        intakeLogRepository.save(log);

        return IntakeCheckResponse.of(supplement);
    }
}