package com.viettel.core.service.impl;

import com.viettel.commons.exception.BusinessException;
import com.viettel.commons.util.ErrorCode;
import com.viettel.core.mapper.CampaignConfigMapperEntity2;
import com.viettel.core.model.bo.ProductType;
import com.viettel.core.model.entity.CampaignPolicy;
import com.viettel.core.model.request.CampaignPolicyRequest;
import com.viettel.core.model.request.CampaignPolicyUpdateRequest;
import com.viettel.core.model.response.CampaignPolicyResponse;
import com.viettel.core.repository.CampaignPolicyRepository;
import com.viettel.core.service.CampaignPolicyService;
import com.viettel.core.service.internal.CampaignPolicyServiceInternal;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
public class CampaignPolicyServiceImpl implements CampaignPolicyServiceInternal {
    private final CampaignPolicyRepository campaignPolicyRepository;

    @Override
    public void create(CampaignPolicyRequest request) {
        CampaignPolicy campaignPolicy = campaignPolicyRepository.findByProductTypeAndProductCodeAndLevel(request.getProductType(), request.getProductCode(), request.getLevel());
        if (campaignPolicy != null) {
            throw new BusinessException(ErrorCode.CAMPAIGN_POLICY_EXIST, ErrorCode.CAMPAIGN_POLICY_EXIST.getMessage());
        }
        campaignPolicyRepository.insert(CampaignConfigMapperEntity2.INSTANCE.map(request));
    }

    @Override
    public void update(Long id, CampaignPolicyUpdateRequest request) {

    }

    @Override
    public CampaignPolicyResponse getDetail(Long id) {
        return null;
    }

    @Override
    public List<CampaignPolicy> getByProductTypeAndProductCode(ProductType productType, String productCode) {
        return campaignPolicyRepository.findByProductTypeAndProductCode(productType, productCode);
    }
}
