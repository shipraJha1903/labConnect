
package com.labconnect.report.service;

import com.labconnect.report.dto.ReportRequest;
import com.labconnect.report.dto.ReportResponse;
import com.labconnect.report.entity.ReportEntity;
import com.labconnect.report.entity.ReportStatus;
import com.labconnect.report.exception.BadRequestException;
import com.labconnect.report.exception.ResourceNotFoundException;
import com.labconnect.report.repository.ReportRepository;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ReportRepository reportRepository;
    private final ModelMapper modelMapper;

    // 1. Create Report
    public ReportResponse saveReport(ReportRequest reportRequest) {

        ReportEntity reportEntity =
                modelMapper.map(reportRequest, ReportEntity.class);

        ReportEntity savedReport = reportRepository.save(reportEntity);

        return modelMapper.map(savedReport, ReportResponse.class);
    }

    // 2. Get Report By ID
    public ReportResponse getReportById(Long reportId) {

        ReportEntity reportEntity = reportRepository.findById(reportId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Report not found with ID: " + reportId));

        return modelMapper.map(reportEntity, ReportResponse.class);
    }

    // 3. Get All Reports
    public List<ReportResponse> getAllReports() {

        List<ReportEntity> reports = reportRepository.findAll();

        return reports.stream()
                .map(report -> modelMapper.map(report, ReportResponse.class))
                .toList();
    }

    // 4. Get Reports By Patient ID
    public List<ReportResponse> getReportsByPatientId(Long patientId) {

        List<ReportEntity> reports =
                reportRepository.findByPatientId(patientId);

        return reports.stream()
                .map(report -> modelMapper.map(report, ReportResponse.class))
                .toList();
    }

    // 5. Get Reports By Doctor ID
    public List<ReportResponse> getReportsByDoctorId(Long doctorId) {

        List<ReportEntity> reports =
                reportRepository.findByDoctorId(doctorId);

        return reports.stream()
                .map(report -> modelMapper.map(report, ReportResponse.class))
                .toList();
    }

    // 6. Update Report
    public ReportResponse updateReport(
            Long reportId, ReportRequest reportRequest) {

        ReportEntity existingReport = reportRepository.findById(reportId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Report not found with ID: " + reportId));

        modelMapper.map(reportRequest, existingReport);

        ReportEntity updatedReport = reportRepository.save(existingReport);

        return modelMapper.map(updatedReport, ReportResponse.class);
    }

    // 7. Update Report Status
    public ReportResponse updateReportStatus(Long reportId, String status) {

        ReportEntity existingReport = reportRepository.findById(reportId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Report not found with ID: " + reportId));

        ReportStatus reportStatus;

        try {
            reportStatus = ReportStatus.valueOf(
                    status.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException | NullPointerException exception) {
            throw new BadRequestException(
                    "Invalid report status: " + status);
        }

        existingReport.setReportStatus(reportStatus);

        ReportEntity updatedReport = reportRepository.save(existingReport);

        return modelMapper.map(updatedReport, ReportResponse.class);
    }

    // 8. Delete Report
    public void deleteReport(Long reportId) {

        ReportEntity existingReport = reportRepository.findById(reportId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Report not found with ID: " + reportId));

        reportRepository.delete(existingReport);
    }
}
