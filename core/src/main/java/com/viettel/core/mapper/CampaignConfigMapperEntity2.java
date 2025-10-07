package com.viettel.core.mapper;

import com.viettel.commons.mapper.BeanMapper;
import com.viettel.core.model.entity.CampaignPolicy;
import com.viettel.core.model.request.CampaignPolicyRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CampaignConfigMapperEntity2 extends BeanMapper<CampaignPolicyRequest, CampaignPolicy> {
    CampaignConfigMapperEntity2 INSTANCE = Mappers.getMapper(CampaignConfigMapperEntity2.class);
}
