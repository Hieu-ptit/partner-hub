package com.viettel.core.service.impl;

import com.viettel.core.model.entity.CommissionApplication;
import com.viettel.core.repository.CommissionApplicationRepository;
import com.viettel.core.service.internal.CommissionApplicationServiceInternal;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Log4j2
@Service
public class CommissionApplicationServiceImpl implements CommissionApplicationServiceInternal {

    private final CommissionApplicationRepository commissionApplicationRepository;

    @Override
    public void updateAll(List<CommissionApplication> commissionApplications) {
        commissionApplicationRepository.saveAll(commissionApplications);
    }
}
