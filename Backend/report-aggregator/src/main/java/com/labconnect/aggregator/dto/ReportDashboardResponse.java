package com.labconnect.aggregator.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportDashboardResponse {
    private ReportResponse report;
    private PatientResponse patient;
    private DoctorResponse doctor;
    private BillingResponse billing;

    private boolean billingAvailable;
}

//This is what our Aggregator will ultimately return to React.