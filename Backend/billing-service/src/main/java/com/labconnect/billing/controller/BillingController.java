package com.labconnect.billing.controller;

import com.labconnect.billing.dto.BillingRequest;
import com.labconnect.billing.dto.BillingResponse;
import com.labconnect.billing.service.BillingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/billings")
@RequiredArgsConstructor
public class BillingController {

    private final BillingService billingService;

    @PostMapping
    public BillingResponse createBilling(
            @Valid @RequestBody BillingRequest request) {
        return billingService.createBilling(request);
    }

    @GetMapping("/{billingId}")
    public BillingResponse getBillingById(
            @PathVariable Long billingId) {
        return billingService.getBillingById(billingId);
    }

    @GetMapping
    public List<BillingResponse> getAllBillings() {
        return billingService.getAllBillings();
    }

    @GetMapping("/patient/{patientId}")
    public List<BillingResponse> getBillingsByPatientId(
            @PathVariable Long patientId) {
        return billingService.getBillingsByPatientId(patientId);
    }

    @GetMapping("/report/{reportId}")
    public BillingResponse getBillingByReportId(
            @PathVariable Long reportId) {
        return billingService.getBillingByReportId(reportId);
    }
}