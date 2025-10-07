package com.viettel.core.model.bo;

import com.dslplatform.json.CompiledJson;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@JsonNaming
@CompiledJson
public class CommissionTier {
    private int level;

}
