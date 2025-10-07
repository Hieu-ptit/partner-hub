package com.viettel.core.repository;

import com.viettel.core.model.entity.CommissionApplication;
import com.viettel.core.model.entity.CommissionSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommissionApplicationRepository extends JpaRepository<CommissionApplication, Long> {
}
