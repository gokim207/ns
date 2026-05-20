package dgsw.hs.kr.ns.domain.service;

import dgsw.hs.kr.ns.domain.dto.request.SupplementCreateRequest;
import dgsw.hs.kr.ns.domain.dto.response.SupplementResponse;
import dgsw.hs.kr.ns.domain.dto.request.SupplementUpdateRequest;
import dgsw.hs.kr.ns.domain.entity.IntakeSchedule;
import dgsw.hs.kr.ns.domain.entity.Supplement;
import dgsw.hs.kr.ns.domain.entity.User;
import dgsw.hs.kr.ns.domain.entity.enums.TimeSlot;
import dgsw.hs.kr.ns.domain.repository.IntakeScheduleJpaRepo;
import dgsw.hs.kr.ns.domain.repository.SupplementJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplementService {

    private final SupplementJpaRepo supplementRepo;
    private final IntakeScheduleJpaRepo intakeScheduleRepo;
    private final UserService userService;

    @Transactional
    public void createSupplement(String email, SupplementCreateRequest request) {
        User user = userService.findByEmail(email);

        Supplement supplement = Supplement.builder()
                .user(user)
                .name(request.getName())
                .manufacturer(request.getManufacturer())
                .stockQuantity(request.getStockQuantity())
                .dosePerIntake(request.getDosePerIntake())
                .alertThreshold(request.getAlertThreshold())
                .build();

        supplementRepo.save(supplement);

        // 복용 시간대 등록
        for (TimeSlot slot : request.getSlots()) {
            IntakeSchedule schedule = IntakeSchedule.builder()
                    .supplement(supplement)
                    .slot(slot)
                    .build();
            intakeScheduleRepo.save(schedule);
        }
    }

    // 내 영양제 전체 조회
    public List<SupplementResponse> getMySupplements(String email) {
        User user = userService.findByEmail(email);
        return supplementRepo.findByUser(user)
                .stream()
                .map(SupplementResponse::from)
                .toList();
    }

    // 영양제 단건 조회
    public SupplementResponse getSupplement(String email, Long supplementId) {
        User user = userService.findByEmail(email);
        Supplement supplement = getSupplementOrThrow(supplementId, user);
        return SupplementResponse.from(supplement);
    }

    // 영양제 수정
    @Transactional
    public void updateSupplement(String email, Long supplementId, SupplementUpdateRequest request) {
        User user = userService.findByEmail(email);
        Supplement supplement = getSupplementOrThrow(supplementId, user);

        supplement.update(
                request.getName(),
                request.getManufacturer(),
                request.getStockQuantity(),
                request.getDosePerIntake(),
                request.getAlertThreshold()
        );

        intakeScheduleRepo.deleteBySupplementId(supplementId);
        for (TimeSlot slot : request.getSlots()) {
            intakeScheduleRepo.save(
                    IntakeSchedule.builder()
                            .supplement(supplement)
                            .slot(slot)
                            .build()
            );
        }
    }

    // 영양제 삭제
    @Transactional
    public void deleteSupplement(String email, Long supplementId) {
        User user = userService.findByEmail(email);
        Supplement supplement = getSupplementOrThrow(supplementId, user);
        intakeScheduleRepo.deleteBySupplementId(supplementId);
        supplementRepo.delete(supplement);
    }

    public Supplement getSupplementOrThrow(Long supplementId, User user) {
        return supplementRepo.findByIdAndUser(supplementId, user)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않거나 접근 권한이 없는 영양제입니다."));
    }
}
