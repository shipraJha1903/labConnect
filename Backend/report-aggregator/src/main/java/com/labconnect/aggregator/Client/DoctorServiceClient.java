
package com.labconnect.aggregator.Client;

import com.labconnect.aggregator.dto.ApiResponse;
import com.labconnect.aggregator.dto.DoctorResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class DoctorServiceClient {

    private final RestClient.Builder restClientBuilder;

    @Value("${services.doctor.url}")
    private String doctorServiceUrl;

    public DoctorResponse getDoctor(Long doctorId) {

        ApiResponse<DoctorResponse> response = restClientBuilder
                .clone()
                .baseUrl(doctorServiceUrl)
                .build()
                .get()
                .uri("/api/v1/doctors/{doctorId}", doctorId)
                .retrieve()
                .body(
                        new ParameterizedTypeReference<ApiResponse<DoctorResponse>>() {}
                );

        if (response == null || response.getData() == null) {
            throw new RuntimeException(
                    "Doctor data not found for ID: " + doctorId
            );
        }

        return response.getData();
    }
}
