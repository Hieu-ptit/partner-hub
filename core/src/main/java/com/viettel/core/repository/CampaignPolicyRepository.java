package com.viettel.core.repository;

import com.viettel.core.model.bo.ProductType;
import com.viettel.core.model.entity.CampaignPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CampaignPolicyRepository extends JpaRepository<CampaignPolicy, Long>, InsertUpdateRepository<CampaignPolicy>, JpaSpecificationExecutor<CampaignPolicy> {
    List<CampaignPolicy> findByProductTypeAndProductCode(ProductType productType, String productCode);

    CampaignPolicy findByProductTypeAndProductCodeAndLevel(ProductType productType, String productCode, String level);
}
