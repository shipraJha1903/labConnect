
package com.labconnect.report.controller;

import com.labconnect.report.dto.ReportRequest;
import com.labconnect.report.dto.ReportResponse;
import com.labconnect.report.service.ReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    // Create Report
    @PostMapping
    public ReportResponse createReport(
            @Valid @RequestBody ReportRequest reportRequest) {

        return reportService.saveReport(reportRequest);
    }

    // Get Report By ID
    @GetMapping("/{reportId}")
    public ReportResponse getReportById(
            @PathVariable Long reportId) {

        return reportService.getReportById(reportId);
    }

    // Get All Reports
    @GetMapping
    public List<ReportResponse> getAllReports() {

        return reportService.getAllReports();
    }

    // Get Reports By Patient ID
    @GetMapping("/patient/{patientId}")
    public List<ReportResponse> getReportsByPatientId(
            @PathVariable Long patientId) {

        return reportService.getReportsByPatientId(patientId);
    }

    // Get Reports By Doctor ID
    @GetMapping("/doctor/{doctorId}")
    public List<ReportResponse> getReportsByDoctorId(
            @PathVariable Long doctorId) {

        return reportService.getReportsByDoctorId(doctorId);
    }

    // Update Report
    @PutMapping("/{reportId}")
    public ReportResponse updateReport(
            @PathVariable Long reportId,
            @Valid @RequestBody ReportRequest reportRequest) {

        return reportService.updateReport(reportId, reportRequest);
    }

    // Update Report Status
    @PatchMapping("/{reportId}/status")
    public ReportResponse updateReportStatus(
            @PathVariable Long reportId,
            @RequestParam String status) {

        return reportService.updateReportStatus(reportId, status);
    }

    // Delete Report
    @DeleteMapping("/{reportId}")
    public void deleteReport(
            @PathVariable Long reportId) {

         reportService.deleteReport(reportId);
    }
}
