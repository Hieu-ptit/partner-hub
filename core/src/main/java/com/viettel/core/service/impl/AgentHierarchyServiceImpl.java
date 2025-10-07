package com.viettel.core.service.impl;

import com.viettel.core.model.entity.AgentHierarchy;
import com.viettel.core.model.entity.Customer;
import com.viettel.core.repository.AgentHierarchyRepository;
import com.viettel.core.service.internal.AgentHierarchyServiceInternal;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
public class AgentHierarchyServiceImpl implements AgentHierarchyServiceInternal {

    private final AgentHierarchyRepository agentHierarchyRepository;

    @Override
    public void createAgentHierarchy(Customer customer) {
        AgentHierarchy parentHierarchy = agentHierarchyRepository.findByCustomerCodeAndIsActive(customer.getParentId(), true);
        AgentHierarchy hierarchy = new AgentHierarchy()
                .setCustomerCode(customer.getCustomerCode())
                .setParentId(customer.getParentId())
                .setIsActive(true)
                .setEffectiveFrom(LocalDate.now())
                .setSnapshotVersion(YearMonth.now().toString());

        if (parentHierarchy == null) {
            // user là F0
            hierarchy.setPath("/" + customer.getCustomerCode() + "/");
            hierarchy.setDepth(0);
            hierarchy.setLevel("F0");
        } else {
            hierarchy.setPath(parentHierarchy.getPath() + customer.getCustomerCode() + "/");
            hierarchy.setDepth(parentHierarchy.getDepth() + 1);
            hierarchy.setLevel("F" + parentHierarchy.getLevel() + 1);
        }
        agentHierarchyRepository.save(hierarchy);
    }

    @Override
    public AgentHierarchy findById(String customerCode) {
        return agentHierarchyRepository.findByCustomerCodeAndIsActive(customerCode, true);
    }

    @Override
    public List<AgentHierarchy> findByCustomerCodeIn(List<String> customerCodes) {
        return agentHierarchyRepository.findByCustomerCodeInAndIsActive(customerCodes, true);
    }
}
