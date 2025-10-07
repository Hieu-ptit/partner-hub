package com.viettel.core.repository;

import com.viettel.core.model.entity.Campaign;
import com.viettel.core.model.entity.CampaignPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long>, InsertUpdateRepository<Campaign>, JpaSpecificationExecutor<Campaign> {
}
