package com.labconnect.aggregator.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponse {
    private Long reportId;
    private Long patientId;
    private Long doctorId;

    private String testName;
    private String testCode;
    private String reportStatus;

    private String result;
    private String remarks;
}
