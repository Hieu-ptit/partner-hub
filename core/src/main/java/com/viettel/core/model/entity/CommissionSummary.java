package com.viettel.core.model.entity;

import com.viettel.core.converter.YearMonthAttributeConverter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.YearMonth;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class CommissionSummary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerCode;

    @Column(length = 10)
    @Convert(converter = YearMonthAttributeConverter.class)
    private YearMonth month; // "2025-10"

    private Long totalCard;
    private Long totalLoan;

    private BigDecimal totalCommissionCard = BigDecimal.ZERO;
    private BigDecimal totalCommissionLoan = BigDecimal.ZERO;
    private BigDecimal totalCommissionAll = BigDecimal.ZERO;
}
