package com.viettel.core.model.entity;

import com.viettel.core.model.bo.ProductType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String referralCode;
    private String customerCode; // FK -> User.id
    private String customerName;
    private ProductType productType; // CARD, LOAN, OD, INSURANCE,...
    private String productCode;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private TransactionStatus status; // PENDING, APPROVED, PAID, CANCELLED

    @Column(length = 10)
    private String snapshotVersion;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum TransactionStatus {PENDING, APPROVED, PAID, CANCELLED}
}
