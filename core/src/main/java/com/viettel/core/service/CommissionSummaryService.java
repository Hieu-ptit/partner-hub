package com.viettel.core.service;

import com.viettel.core.model.response.CommissionSummaryResponse;

import java.util.List;

public interface CommissionSummaryService {
    List<CommissionSummaryResponse> getCommissionSummary(String currentMonth);
}
