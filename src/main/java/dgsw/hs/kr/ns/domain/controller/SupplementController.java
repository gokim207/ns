package dgsw.hs.kr.ns.domain.controller;

import dgsw.hs.kr.ns.domain.dto.request.SupplementCreateRequest;
import dgsw.hs.kr.ns.domain.dto.request.SupplementUpdateRequest;
import dgsw.hs.kr.ns.domain.dto.response.SupplementResponse;
import dgsw.hs.kr.ns.domain.service.SupplementService;
import dgsw.hs.kr.ns.global.jwt.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supplements")
@RequiredArgsConstructor
public class SupplementController {

    private final SupplementService supplementService;

    // 영양제 등록
    @PostMapping
    public ResponseEntity<Void> createSupplement(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody SupplementCreateRequest request) {
        supplementService.createSupplement(userDetails.getUsername(), request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // 내 영양제 전체 조회
    @GetMapping
    public ResponseEntity<List<SupplementResponse>> getMySupplements(
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(
                supplementService.getMySupplements(userDetails.getUsername()));
    }

    // 영양제 단건 조회
    @GetMapping("/{supplementId}")
    public ResponseEntity<SupplementResponse> getSupplement(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable Long supplementId) {
        return ResponseEntity.ok(
                supplementService.getSupplement(userDetails.getUsername(), supplementId));
    }

    // 영양제 수정
    @PutMapping("/{supplementId}")
    public ResponseEntity<Void> updateSupplement(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable Long supplementId,
            @RequestBody SupplementUpdateRequest request) {
        supplementService.updateSupplement(userDetails.getUsername(), supplementId, request);
        return ResponseEntity.ok().build();
    }

    // 영양제 삭제
    @DeleteMapping("/{supplementId}")
    public ResponseEntity<Void> deleteSupplement(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable Long supplementId) {
        supplementService.deleteSupplement(userDetails.getUsername(), supplementId);
        return ResponseEntity.noContent().build();
    }
}
