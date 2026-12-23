package com.labconnect.billing.service;

import com.labconnect.billing.dto.BillingRequest;
import com.labconnect.billing.dto.BillingResponse;
import com.labconnect.billing.entity.BillingEntity;
import com.labconnect.billing.entity.BillingStatus;
import com.labconnect.billing.exception.ResourceNotFoundException;
import com.labconnect.billing.repository.BillingRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BillingService {

    private final BillingRepository billingRepository;
    private final ModelMapper modelMapper;

    public BillingResponse createBilling(BillingRequest request) {

        BillingEntity billing = modelMapper.map(request, BillingEntity.class);

        billing.setPaymentStatus(BillingStatus.PENDING);

        BillingEntity savedBilling = billingRepository.save(billing);

        return modelMapper.map(savedBilling, BillingResponse.class);
    }

    public BillingResponse getBillingById(Long billingId) {

        BillingEntity billing = billingRepository.findById(billingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Billing not found with id: " + billingId));

        return modelMapper.map(billing, BillingResponse.class);
    }

    public List<BillingResponse> getAllBillings() {

        return billingRepository.findAll()
                .stream()
                .map(billing -> modelMapper.map(billing, BillingResponse.class))
                .toList();
    }

    public List<BillingResponse> getBillingsByPatientId(Long patientId) {

        return billingRepository.findByPatientId(patientId)
                .stream()
                .map(billing -> modelMapper.map(billing, BillingResponse.class))
                .toList();
    }

    public BillingResponse getBillingByReportId(Long reportId) {

        BillingEntity billing = billingRepository.findByReportId(reportId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Billing not found for report id: " + reportId));

        return modelMapper.map(billing, BillingResponse.class);
    }
}