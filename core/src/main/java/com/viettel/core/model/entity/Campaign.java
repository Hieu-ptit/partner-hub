package com.viettel.core.model.entity;

import com.dslplatform.json.CompiledJson;
import com.viettel.core.model.bo.ProductType;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.envers.Audited;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@CompiledJson
@Data
@Accessors(chain = true)
@Entity
@Audited
public class Campaign {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String name;
    String code;
    @Enumerated(EnumType.STRING)
    ProductType productType;
    LocalDateTime startDate;
    LocalDateTime endDate;
}
