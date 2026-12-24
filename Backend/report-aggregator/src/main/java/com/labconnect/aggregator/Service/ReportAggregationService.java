
package com.labconnect.aggregator.Service;

import com.labconnect.aggregator.Client.BillingServiceClient;
import com.labconnect.aggregator.Client.DoctorServiceClient;
import com.labconnect.aggregator.Client.PatientServiceClient;
import com.labconnect.aggregator.Client.ReportServiceClient;

import com.labconnect.aggregator.dto.BillingResponse;
import com.labconnect.aggregator.dto.DoctorResponse;
import com.labconnect.aggregator.dto.PatientResponse;
import com.labconnect.aggregator.dto.ReportDashboardResponse;
import com.labconnect.aggregator.dto.ReportResponse;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Service
public class ReportAggregationService {

    private final ReportServiceClient reportClient;
    private final PatientServiceClient patientClient;
    private final DoctorServiceClient doctorClient;
    private final BillingServiceClient billingClient;
    private final Executor downstreamExecutor;

    public ReportAggregationService(
            ReportServiceClient reportClient,
            PatientServiceClient patientClient,
            DoctorServiceClient doctorClient,
            BillingServiceClient billingClient,
            @Qualifier("downstreamExecutor") Executor downstreamExecutor) {

        this.reportClient = reportClient;
        this.patientClient = patientClient;
        this.doctorClient = doctorClient;
        this.billingClient = billingClient;
        this.downstreamExecutor = downstreamExecutor;
    }

    public ReportDashboardResponse getDashboardReport(Long reportId) {

        System.out.println(">>> Aggregation Service reached");

        // Step 1: Fetch medical report first
        System.out.println(">>> Calling Report Service");

        ReportResponse report = reportClient.getReport(reportId);

        System.out.println(">>> Report received: " + report);

        // Step 2: Fetch Patient asynchronously
        CompletableFuture<PatientResponse> patientFuture =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        System.out.println(">>> Calling Patient Service");

                        PatientResponse patient =
                                patientClient.getPatient(report.getPatientId());

                        System.out.println(">>> Patient response: " + patient);

                        return patient;

                    } catch (Exception exception) {
                        System.out.println(">>> Patient Service failed: "
                                + exception.getMessage());
                        throw new RuntimeException(exception);
                    }
                }, downstreamExecutor);

        // Step 3: Fetch Doctor asynchronously
        CompletableFuture<DoctorResponse> doctorFuture =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        System.out.println(">>> Calling Doctor Service");

                        DoctorResponse doctor =
                                doctorClient.getDoctor(report.getDoctorId());

                        System.out.println(">>> Doctor response: " + doctor);

                        return doctor;

                    } catch (Exception exception) {
                        System.out.println(">>> Doctor Service failed: "
                                + exception.getMessage());
                        throw new RuntimeException(exception);
                    }
                }, downstreamExecutor);

        // Step 4: Fetch Billing asynchronously
        CompletableFuture<BillingResponse> billingFuture =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        System.out.println(">>> Calling Billing Service");

                        BillingResponse billing =
                                billingClient.getBilling(reportId);

                        System.out.println(">>> Billing response: " + billing);

                        return billing;

                    } catch (Exception exception) {
                        System.out.println(">>> Billing Service failed: "
                                + exception.getMessage());
                        throw new RuntimeException(exception);
                    }
                }, downstreamExecutor);

        // Step 5: Handle Billing failure independently
        CompletableFuture<BillingResponse> safeBillingFuture =
                billingFuture.exceptionally(exception -> {
                    System.out.println(">>> Billing fallback activated");
                    return null;
                });

        // Step 6: Collect responses
        PatientResponse patient = patientFuture.join();
        DoctorResponse doctor = doctorFuture.join();
        BillingResponse billing = safeBillingFuture.join();

        System.out.println(">>> Patient received: " + patient);
        System.out.println(">>> Doctor received: " + doctor);
        System.out.println(">>> Billing received: " + billing);

        // Step 7: Build dashboard response
        return ReportDashboardResponse.builder()
                .report(report)
                .patient(patient)
                .doctor(doctor)
                .billing(billing)
                .billingAvailable(billing != null)
                .build();
    }
}
