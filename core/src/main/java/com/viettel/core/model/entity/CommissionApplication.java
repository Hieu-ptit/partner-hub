package com.viettel.core.model.entity;
import com.viettel.core.model.bo.CommissionType;
import com.viettel.core.model.bo.PayoutStatus;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class CommissionApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long appId; // FK -> ProductTransaction.id
    private String customerCode;   // FK -> User.id

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private CommissionType commissionType; // DIRECT, OVERRIDE, BONUS

    private Integer level; // F0=0, F1=1,...

    private BigDecimal commissionAmount;

    @Column(length = 3)
    private String currency = "VND";

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private PayoutStatus payoutStatus; // PENDING, PAID, REVERSED

    private LocalDateTime payoutDate;

    @Column(length = 10)
    private String snapshotVersion;

    private Boolean isActive = true;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
