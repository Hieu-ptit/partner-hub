package com.viettel.core.mapper;

import com.viettel.commons.mapper.BeanMapper;
import com.viettel.core.model.entity.CampaignPolicy;
import com.viettel.core.model.entity.CommissionSummary;
import com.viettel.core.model.request.CampaignPolicyRequest;
import com.viettel.core.model.response.CommissionSummaryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CommissionMapperToResponse extends BeanMapper<CommissionSummary, CommissionSummaryResponse> {
    CommissionMapperToResponse INSTANCE = Mappers.getMapper(CommissionMapperToResponse.class);
}
