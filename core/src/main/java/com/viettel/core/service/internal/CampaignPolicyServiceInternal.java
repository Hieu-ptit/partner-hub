package com.viettel.core.service.internal;

import com.viettel.core.model.bo.ProductType;
import com.viettel.core.model.entity.CampaignPolicy;
import com.viettel.core.service.CampaignPolicyService;

import java.util.List;

public interface CampaignPolicyServiceInternal extends CampaignPolicyService {
    List<CampaignPolicy> getByProductTypeAndProductCode(ProductType productType, String productCode);
}
