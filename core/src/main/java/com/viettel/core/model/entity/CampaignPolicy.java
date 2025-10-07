package com.viettel.core.model.entity;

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
@Entity
@Audited
public class CampaignPolicy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    Long campaignId;
    String productCode;
    String productName;
    @Enumerated(EnumType.STRING)
    ProductType productType;
    String level; // F0 = 0, F1 = 1, ...
    BigDecimal directValue; // số tiền
    BigDecimal overridePercent; // % từ tuyến dưới
    Integer targetValue; // chỉ tiêu
    BigDecimal bonusValue; //Tiền thưởng nếu đạt target
    BigDecimal capLimit; // Hạn mức chi trả trong kỳ
//    @Column(columnDefinition = "jsonb")
//    String formulaJson; // công thức động nếu cần


    BigDecimal maxPayoutPerReferrer;            // Hạn mức theo người giới thiệu
    BigDecimal maxPayoutPerReferrerPerPeriod;   // Hạn mức người giới thiệu trong kỳ
    BigDecimal maxPayoutPerCampaignPeriod;      // Hạn mức theo kỳ toàn chương trình
    BigDecimal maxPayoutTotalCampaign;          // Hạn mức toàn bộ chương trình

}
