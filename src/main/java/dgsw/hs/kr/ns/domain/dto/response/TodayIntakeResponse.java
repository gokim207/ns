package dgsw.hs.kr.ns.domain.dto.response;

import dgsw.hs.kr.ns.domain.entity.Supplement;
import dgsw.hs.kr.ns.domain.entity.enums.TimeSlot;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class TodayIntakeResponse {
    private Long supplementId;
    private String name;
    private TimeSlot slot;
    private boolean taken;
    private boolean lowStock;

    public static TodayIntakeResponse of(Supplement supplement, TimeSlot slot, boolean taken) {
        return TodayIntakeResponse.builder()
                .supplementId(supplement.getId())
                .name(supplement.getName())
                .slot(slot)
                .taken(taken)
                .lowStock(supplement.isLowStock())
                .build();
    }
}
