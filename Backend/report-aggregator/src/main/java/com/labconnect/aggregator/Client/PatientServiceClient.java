
package com.labconnect.aggregator.Client;

import com.labconnect.aggregator.dto.ApiResponse;
import com.labconnect.aggregator.dto.PatientResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class PatientServiceClient {

    private final RestClient.Builder restClientBuilder;

    @Value("${services.patient.url}")
    private String patientServiceUrl;

    public PatientResponse getPatient(Long patientId) {

        ApiResponse<PatientResponse> response = restClientBuilder
                .clone()
                .baseUrl(patientServiceUrl)
                .build()
                .get()
                .uri("/api/v1/patients/{patientId}", patientId)
                .retrieve()
                .body(
                        new ParameterizedTypeReference<ApiResponse<PatientResponse>>() {}
                );

        if (response == null || response.getData() == null) {
            throw new RuntimeException(
                    "Patient data not found for ID: " + patientId
            );
        }

        return response.getData();
    }
}
