package com.labconnect.aggregator.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponse {

    @JsonProperty("id")
    private Long reportId;
    private Long patientId;
    private Long doctorId;

    private String testName;
    private String testCode;
    private String reportStatus;

    private String result;
    private String remarks;
}
