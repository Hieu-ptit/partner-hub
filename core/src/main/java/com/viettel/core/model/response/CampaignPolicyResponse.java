package com.viettel.core.model.response;

import com.dslplatform.json.CompiledJson;
import com.viettel.core.model.bo.ProductType;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.envers.Audited;

import javax.persistence.*;
import java.math.BigDecimal;

@CompiledJson
@Data
@Accessors(chain = true)
public class CampaignPolicyResponse {
    private Long id;
    private Long campaignId;
    private String productCode;
    private String productName;
    private ProductType productType;
    private Integer level;
    private BigDecimal directValue;
    private BigDecimal overridePercent;
    private Integer targetValue;
    private BigDecimal bonusValue;
    private BigDecimal capLimit;
    private BigDecimal maxPayoutPerReferrer;
    private BigDecimal maxPayoutPerReferrerPerPeriod;
    private BigDecimal maxPayoutPerCampaignPeriod;
    private BigDecimal maxPayoutTotalCampaign;
}
