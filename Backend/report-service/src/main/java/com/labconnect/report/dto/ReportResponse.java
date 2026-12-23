package com.labconnect.report.dto;

import com.labconnect.report.entity.ReportStatus;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponse {

    private Long id;
    private Long patientId;
    private Long doctorId;
    private String testName;
    private String testCode;
    private ReportStatus reportStatus;
    private String result;
    private String remarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}