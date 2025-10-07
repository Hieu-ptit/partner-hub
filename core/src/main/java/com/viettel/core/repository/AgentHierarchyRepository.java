package com.viettel.core.repository;

import com.viettel.core.model.entity.AgentHierarchy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface AgentHierarchyRepository extends JpaRepository<AgentHierarchy, String> {
    AgentHierarchy findByCustomerCodeAndIsActive(String customerCode, boolean isActive);

    List<AgentHierarchy> findByCustomerCodeInAndIsActive(List<String> customerCode, Boolean isActive);
}
