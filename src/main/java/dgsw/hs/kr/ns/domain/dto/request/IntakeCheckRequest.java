package dgsw.hs.kr.ns.domain.dto.request;

import dgsw.hs.kr.ns.domain.entity.enums.TimeSlot;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class IntakeCheckRequest {
    private Long supplementId;
    private TimeSlot slot;
}