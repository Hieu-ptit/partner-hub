package com.viettel.core.service.internal;

import com.viettel.core.model.entity.CommissionApplication;
import com.viettel.core.model.entity.Customer;

import java.util.List;

public interface CommissionApplicationServiceInternal{
    void updateAll(List<CommissionApplication> commissionApplications);
}
