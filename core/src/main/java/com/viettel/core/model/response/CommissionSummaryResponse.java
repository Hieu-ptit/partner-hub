package com.viettel.core.model.response;

import com.dslplatform.json.CompiledJson;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@CompiledJson
public class CommissionSummaryResponse {
    private Long id;
    private String customerCode;
    @JsonFormat(pattern = "yyyy-MM")
    private String month; // "2025-10"
    private Long totalCard;
    private Long totalLoan;
    private BigDecimal totalCommissionCard;
    private BigDecimal totalCommissionLoan;
    private BigDecimal totalCommissionAll;
}
