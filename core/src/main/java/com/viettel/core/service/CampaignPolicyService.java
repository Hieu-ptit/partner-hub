package com.viettel.core.service;

import com.viettel.core.model.request.CampaignPolicyRequest;
import com.viettel.core.model.request.CampaignPolicyUpdateRequest;
import com.viettel.core.model.response.CampaignPolicyResponse;

public interface CampaignPolicyService {
    void create(CampaignPolicyRequest request);

    void update(Long id, CampaignPolicyUpdateRequest request);

    CampaignPolicyResponse getDetail(Long id);
}
