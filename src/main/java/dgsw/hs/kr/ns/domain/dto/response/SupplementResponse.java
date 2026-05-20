package dgsw.hs.kr.ns.domain.dto.response;

import dgsw.hs.kr.ns.domain.entity.Supplement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@AllArgsConstructor
@Getter
@Builder
public class SupplementResponse {
    private Long supplementId;
    private String name;
    private String manufacturer;
    private int stockQuantity;
    private int dosePerIntake;
    private int alertThreshold;
    private boolean lowStock;

    public static SupplementResponse from(Supplement supplement) {
        return SupplementResponse.builder()
                .supplementId(supplement.getId())
                .name(supplement.getName())
                .manufacturer(supplement.getManufacturer())
                .stockQuantity(supplement.getStockQuantity())
                .dosePerIntake(supplement.getDosePerIntake())
                .alertThreshold(supplement.getAlertThreshold())
//                .lowStock(supplement.isLowStock())
                .build();
    }

}
