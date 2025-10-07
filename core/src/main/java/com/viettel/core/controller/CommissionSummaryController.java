package com.viettel.core.controller;

import com.viettel.commons.model.response.Response;
import com.viettel.core.model.request.CampaignPolicyRequest;
import com.viettel.core.model.request.CampaignPolicyUpdateRequest;
import com.viettel.core.model.response.CampaignPolicyResponse;
import com.viettel.core.service.CampaignPolicyService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.Positive;

@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/commission-summary")
public class CommissionSummaryController {
    private final CampaignPolicyService campaignPolicyService;

    @GetMapping("/filter")
    public Response<Void> filter() {
//        campaignPolicyService.filter(request);
        return Response.ofSucceeded();
    }

    @GetMapping("/detail/{id}")
    public Response<CampaignPolicyResponse> getDetail(@PathVariable @Positive Long id) {
        return Response.ofSucceeded(campaignPolicyService.getDetail(id));
    }

    @PostMapping
    public Response<Void> create(@Valid @RequestBody CampaignPolicyRequest request) {
        campaignPolicyService.create(request);
        return Response.ofSucceeded();
    }

    @PostMapping("/{id}")
    public Response<Void> update(@PathVariable @Positive Long id, @Valid @RequestBody CampaignPolicyUpdateRequest request) {
        campaignPolicyService.update(id, request);
        return Response.ofSucceeded();
    }

}



