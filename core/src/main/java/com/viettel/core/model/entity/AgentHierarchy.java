package com.viettel.core.model.entity;

import lombok.*;
import lombok.experimental.Accessors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AgentHierarchy {
    @Id
    private String customerCode; // FK -> User.id
    private String parentId;
    private String path;
    private Integer depth;
    private String level;
    private Boolean isActive = true;
    private LocalDate effectiveFrom;
    private LocalDate effectiveTo;
    @Column(length = 10)
    private String snapshotVersion; // VD: "2025-10"
}
