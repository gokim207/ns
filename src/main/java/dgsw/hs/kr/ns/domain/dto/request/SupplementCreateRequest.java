package dgsw.hs.kr.ns.domain.dto.request;

import dgsw.hs.kr.ns.domain.entity.enums.TimeSlot;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class SupplementCreateRequest {
    private String name;
    private String manufacturer;
    private int stockQuantity;
    private int dosePerIntake;
    private int alertThreshold;
    private List<TimeSlot> slots;
}
