package dgsw.hs.kr.ns.domain.dto.response;

import dgsw.hs.kr.ns.domain.entity.Supplement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class IntakeCheckResponse {
    private Long supplementId;
    private String name;
    private int remainingStock;
    private boolean lowStock;
    private String message;

    public static IntakeCheckResponse of(Supplement supplement) {
        String message = supplement.isLowStock()
                ? "복용 완료 재고가 " + supplement.getStockQuantity() + "개 남았습니다."
                : "복용 완료";

        return IntakeCheckResponse.builder()
                .supplementId(supplement.getId())
                .name(supplement.getName())
                .remainingStock(supplement.getStockQuantity())
                .lowStock(supplement.isLowStock())
                .message(message)
                .build();
    }
}
