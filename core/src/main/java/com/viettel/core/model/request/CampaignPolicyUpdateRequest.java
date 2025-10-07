package com.viettel.core.model.request;

import com.viettel.core.model.bo.ProductType;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
public class CampaignPolicyUpdateRequest {
    private Long campaignId;
    private String productCode;
    private String productName;
    private ProductType productType;
    private Integer level; // F0 = 0, F1 = 1, ...
    private BigDecimal directValue; // số tiền hoặc tỷ lệ
    private BigDecimal overridePercent; // % từ tuyến dưới
    private Integer targetValue; // chỉ tiêu
    private BigDecimal bonusValue; //Tiền thưởng nếu đạt target
    private BigDecimal capLimit; // Hạn mức chi trả trong kỳ
    private BigDecimal maxPayoutPerReferrer;            // Hạn mức theo người giới thiệu
    private BigDecimal maxPayoutPerReferrerPerPeriod;   // Hạn mức người giới thiệu trong kỳ
    private BigDecimal maxPayoutPerCampaignPeriod;      // Hạn mức theo kỳ toàn chương trình
    private BigDecimal maxPayoutTotalCampaign;
}
