package com.viettel.core.service.internal;

import com.viettel.core.model.entity.AgentHierarchy;
import com.viettel.core.model.entity.Customer;
import com.viettel.core.service.AgentHierarchyService;

import java.util.List;

public interface AgentHierarchyServiceInternal extends AgentHierarchyService {
    void createAgentHierarchy(Customer customer);
    AgentHierarchy findById(String customerCode);
    List<AgentHierarchy> findByCustomerCodeIn(List<String> customerCodes);
}
