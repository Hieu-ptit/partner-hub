package com.viettel.core.service;

import com.viettel.core.mapper.CommissionMapperToResponse;
import com.viettel.core.model.entity.CommissionSummary;
import com.viettel.core.model.response.CommissionSummaryResponse;
import com.viettel.core.repository.CommissionSummaryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.List;
import java.util.stream.IntStream;

@RequiredArgsConstructor
@Service
@Log4j2
public class CommissionSummaryServiceImpl implements CommissionSummaryService {

    private final CommissionSummaryRepository commissionSummaryRepository;

    @Override
    public List<CommissionSummaryResponse> getCommissionSummary(String currentMonth) {
        YearMonth ym = YearMonth.parse(currentMonth); // "2025-10"
        List<YearMonth> lastFourMonth = IntStream.rangeClosed(0, 3)
                .mapToObj(ym::minusMonths)
                .toList();
        List<CommissionSummary> commissionSummaryList = commissionSummaryRepository.findByMonth(lastFourMonth);
        return CommissionMapperToResponse.INSTANCE.mapList(commissionSummaryList);
    }
}
