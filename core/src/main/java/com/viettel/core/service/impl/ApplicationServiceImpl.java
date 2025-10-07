package com.viettel.core.service.impl;

import com.hazelcast.internal.util.CollectionUtil;
import com.viettel.commons.exception.BusinessException;
import com.viettel.commons.util.ErrorCode;
import com.viettel.core.model.bo.CommissionType;
import com.viettel.core.model.bo.PayoutStatus;
import com.viettel.core.model.entity.*;
import com.viettel.core.repository.ApplicationRepository;
import com.viettel.core.service.ApplicationService;
import com.viettel.core.service.CampaignPolicyService;
import com.viettel.core.service.internal.AgentHierarchyServiceInternal;
import com.viettel.core.service.internal.CampaignPolicyServiceInternal;
import com.viettel.core.service.internal.CommissionApplicationServiceInternal;
import com.viettel.core.service.internal.CustomerServiceInternal;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@RequiredArgsConstructor
@Service
@Log4j2
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final CommissionApplicationServiceInternal commissionApplicationServiceInternal;
    private final CustomerServiceInternal customerServiceInternal;
    private final AgentHierarchyServiceInternal agentHierarchyServiceInternal;
    private final CampaignPolicyServiceInternal campaignPolicyServiceInternal;

    @Transactional
    public void updateApplication(Long id) {
        //todo update app
        Application application = applicationRepository.findById(id).orElseThrow(
                () -> new BusinessException(ErrorCode.ACCOUNT_NOT_FOUND, "Application not found"));

        List<CampaignPolicy> campaignPolicies = campaignPolicyServiceInternal.getByProductTypeAndProductCode(application.getProductType(), application.getProductCode());
        Map<String, CampaignPolicy> campaignPolicyMap = campaignPolicies.stream().collect(Collectors.toMap(CampaignPolicy::getLevel, Function.identity()));
        Customer customer = customerServiceInternal.findByCustomerCode(application.getCustomerCode());

        AgentHierarchy agentHierarchy = agentHierarchyServiceInternal.findById(customer.getCustomerCode());
        List<String> cusCodeList = Arrays.stream(agentHierarchy.getPath().split("/"))
                .filter(s -> !s.isBlank())
                .toList();
        List<AgentHierarchy> agentHierarchies = agentHierarchyServiceInternal.findByCustomerCodeIn(cusCodeList);
        Map<String, AgentHierarchy> agentHierarchyMap = agentHierarchies.stream().collect(Collectors.toMap(AgentHierarchy::getCustomerCode, Function.identity()));
        int level = 0;
        CampaignPolicy campaignPolicy = campaignPolicyMap.get(agentHierarchy.getLevel());
        if (campaignPolicy == null) {
            throw new BusinessException(ErrorCode.CAMPAIGN_NOT_FOUND, ErrorCode.CAMPAIGN_NOT_FOUND.getMessage() + agentHierarchy.getLevel());
        }
        CommissionApplication commissionApplication = saveCommission(application, customer.getCustomerCode(), CommissionType.DIRECT, level, campaignPolicy.getDirectValue());

        List<String> ancestors = cusCodeList.subList(0, cusCodeList.size() - 1);
        List<CommissionApplication> commissionApplications = new java.util.ArrayList<>(IntStream.range(0, ancestors.size())
                .mapToObj(i -> {
                    String code = ancestors.get(i);
                    int currentLevel = i + 1;
                    return mapToEntityList(code, agentHierarchyMap, campaignPolicyMap, application, currentLevel);
                })
                .toList());
        commissionApplications.add(commissionApplication);
        if (!CollectionUtil.isEmpty(commissionApplications)) {
            commissionApplicationServiceInternal.updateAll(commissionApplications);
        }
    }

    private CommissionApplication mapToEntityList(String code, Map<String, AgentHierarchy> agentHierarchyMap, Map<String, CampaignPolicy> campaignPolicyMap, Application application, int level) {
        AgentHierarchy agentHierarchy = agentHierarchyMap.get(code);
        if (agentHierarchy == null) {
            throw new BusinessException(ErrorCode.CUSTOMER_NOT_FOUND, ErrorCode.CUSTOMER_NOT_FOUND.getMessage());
        }
        CampaignPolicy campaignPolicy = campaignPolicyMap.get(agentHierarchy.getLevel());
        if (campaignPolicy == null) {
            throw new BusinessException(ErrorCode.CAMPAIGN_NOT_FOUND, ErrorCode.CAMPAIGN_NOT_FOUND.getMessage() + agentHierarchy.getLevel());
        }
        return saveCommission(application, agentHierarchy.getCustomerCode(), CommissionType.OVERRIDE, level, campaignPolicy.getDirectValue());
    }

    private CommissionApplication saveCommission(Application txn, String customerCode,
                                CommissionType type, int level, BigDecimal amount) {
        return new CommissionApplication()
                .setAppId(txn.getId())
                .setCustomerCode(customerCode)
                .setCommissionType(type)
                .setLevel(level)
                .setCommissionAmount(amount)
                .setSnapshotVersion(txn.getSnapshotVersion())
                .setIsActive(true)
                .setPayoutStatus(PayoutStatus.PENDING);
    }
}
