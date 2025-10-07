package com.viettel.core.repository;

import com.viettel.core.model.entity.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Customer findByCustomerCodeAndIsActive(String customerCode, Boolean isActive);
}
