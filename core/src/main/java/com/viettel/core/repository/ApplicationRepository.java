package com.viettel.core.repository;

import com.viettel.core.model.entity.Application;
import com.viettel.core.model.entity.CommissionSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
}
