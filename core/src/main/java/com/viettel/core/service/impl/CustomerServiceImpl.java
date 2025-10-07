package com.viettel.core.service.impl;

import com.viettel.commons.exception.BusinessException;
import com.viettel.commons.util.ErrorCode;
import com.viettel.core.model.entity.Customer;
import com.viettel.core.repository.CustomerRepository;
import com.viettel.core.service.internal.CustomerServiceInternal;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Log4j2
public class CustomerServiceImpl implements CustomerServiceInternal {

    private final CustomerRepository customerRepository;

    @Override
    public Customer findByCustomerCode(String customerCode) {
        Customer customer = customerRepository.findByCustomerCodeAndIsActive(customerCode, Boolean.TRUE);
        if (customer == null) {
            throw new BusinessException(ErrorCode.CANT_UPDATE_BOX_DEF, ErrorCode.ACCOUNT_NOT_FOUND.getMessage());
        }
        return customer;
    }
}
