package com.viettel.core.service.internal;

import com.viettel.core.model.entity.Customer;

public interface CustomerServiceInternal {
    Customer findByCustomerCode(String customerCode);
}
