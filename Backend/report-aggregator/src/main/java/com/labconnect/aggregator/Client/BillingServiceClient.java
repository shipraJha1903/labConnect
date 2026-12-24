
package com.labconnect.aggregator.Client;

import com.labconnect.aggregator.dto.ApiResponse;
import com.labconnect.aggregator.dto.BillingResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class BillingServiceClient {

    private final RestClient.Builder restClientBuilder;

    @Value("${services.billing.url}")
    private String billingServiceUrl;

    public BillingResponse getBilling(Long reportId) {

        ApiResponse<BillingResponse> response = restClientBuilder
                .clone()
                .baseUrl(billingServiceUrl)
                .build()
                .get()
                .uri("/api/v1/billings/report/{reportId}", reportId)
                .retrieve()
                .body(
                        new ParameterizedTypeReference<ApiResponse<BillingResponse>>() {}
                );

        if (response == null || response.getData() == null) {
            throw new RuntimeException(
                    "Billing data not found for report ID: " + reportId
            );
        }

        return response.getData();
    }
}
