package dgsw.hs.kr.ns.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "supplement")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Supplement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "supplement_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "manufacturer", length = 100)
    private String manufacturer;

    @Column(name = "stock_quantity", nullable = false)
    private int stockQuantity;

    @Column(name = "dose_per_intake", nullable = false)
    private int dosePerIntake;

    @Column(name = "alert_threshold", nullable = false)
    private int alertThreshold;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    @Builder
    private Supplement(User user, String name, String manufacturer,
                       int stockQuantity, int dosePerIntake, int alertThreshold) {
        this.user = user;
        this.name = name;
        this.manufacturer = manufacturer;
        this.stockQuantity = stockQuantity;
        this.dosePerIntake = dosePerIntake;
        this.alertThreshold = alertThreshold;
    }

    public void update(String name, String manufacturer,
                       int stockQuantity, int dosePerIntake, int alertThreshold) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.stockQuantity = stockQuantity;
        this.dosePerIntake = dosePerIntake;
        this.alertThreshold = alertThreshold;
    }

    public void deductStock() {
        if (this.stockQuantity < this.dosePerIntake) {
            throw new IllegalStateException("재고가 부족합니다.");
        }
        this.stockQuantity -= this.dosePerIntake;
    }

    public boolean isLowStock() {
        return this.stockQuantity <= this.alertThreshold;
    }
}