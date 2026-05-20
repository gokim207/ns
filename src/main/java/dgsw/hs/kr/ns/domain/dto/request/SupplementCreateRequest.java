package dgsw.hs.kr.ns.domain.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SupplementCreateRequest {
    private String name;
    private String manufacturer;
    private int stockQuantity;
    private int dosePerIntake;
    private int alertThreshold;
}
