package com.labconnect.report.dto;

import com.labconnect.report.entity.ReportStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportRequest {

    @NotNull(message = "Patient ID is required")
    private Long patientId;

    @NotNull(message = "Doctor ID is required")
    private Long doctorId;

    @NotBlank(message = "Test name is required")
    private String testName;

    @NotBlank(message = "Test code is required")
    private String testCode;

    @NotNull(message = "Report status is required")
    private ReportStatus reportStatus;

    private String result;

    private String remarks;
}