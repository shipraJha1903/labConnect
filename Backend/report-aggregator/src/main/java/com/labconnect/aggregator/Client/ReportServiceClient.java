
package com.labconnect.aggregator.Client;

import com.labconnect.aggregator.dto.ApiResponse;
import com.labconnect.aggregator.dto.ReportResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class ReportServiceClient {

    private final RestClient.Builder restClientBuilder;

    @Value("${services.report.url}")
    private String reportServiceUrl;

    public ReportResponse getReport(Long reportId) {

        ApiResponse<ReportResponse> response = restClientBuilder
                .baseUrl(reportServiceUrl)
                .build()
                .get()
                .uri("/api/v1/reports/{reportId}", reportId)
                .retrieve()
                .body(
                        new ParameterizedTypeReference<ApiResponse<ReportResponse>>() {}
                );

        if (response == null || response.getData() == null) {
            throw new RuntimeException(
                    "Report data not found for ID: " + reportId
            );
        }

        return response.getData();
    }
}
