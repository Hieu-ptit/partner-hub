package com.viettel.core.repository;

import com.viettel.core.model.entity.AgentHierarchy;
import com.viettel.core.model.entity.CommissionSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.YearMonth;
import java.util.List;

@Repository
public interface CommissionSummaryRepository extends JpaRepository<CommissionSummary, Long> {

    @Query("SELECT s FROM CommissionSummary s WHERE s.month in :month")
    List<CommissionSummary> findByMonth(@Param("month") List<YearMonth> month);
}
