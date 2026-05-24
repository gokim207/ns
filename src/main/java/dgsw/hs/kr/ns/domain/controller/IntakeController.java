package dgsw.hs.kr.ns.domain.controller;

import dgsw.hs.kr.ns.domain.dto.request.IntakeCheckRequest;
import dgsw.hs.kr.ns.domain.dto.response.IntakeCheckResponse;
import dgsw.hs.kr.ns.domain.dto.response.TodayIntakeResponse;
import dgsw.hs.kr.ns.domain.entity.enums.TimeSlot;
import dgsw.hs.kr.ns.domain.service.IntakeService;
import dgsw.hs.kr.ns.global.jwt.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/intake")
@RequiredArgsConstructor
public class IntakeController {

    private final IntakeService intakeService;

    // 오늘의 복용 리스트 조회
    @GetMapping("/today")
    public ResponseEntity<List<TodayIntakeResponse>> getTodayIntakeList(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam TimeSlot slot) {
        return ResponseEntity.ok(
                intakeService.getTodayIntakeList(userDetails.getUsername(), slot));
    }

    // 복용 체크
    @PostMapping("/check")
    public ResponseEntity<IntakeCheckResponse> checkIntake(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody IntakeCheckRequest request) {
        return ResponseEntity.ok(
                intakeService.checkIntake(userDetails.getUsername(), request));
    }
}