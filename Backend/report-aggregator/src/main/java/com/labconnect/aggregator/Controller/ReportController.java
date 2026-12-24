package com.labconnect.aggregator.Controller;

import com.labconnect.aggregator.Service.ReportAggregationService;
import com.labconnect.aggregator.dto.ReportDashboardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportAggregationService reportAggregationService;

    @GetMapping("/{reportId}")
    public ReportDashboardResponse getReport(@PathVariable Long reportId){
        System.out.println(">>> ReportController reached: " + reportId);
        return reportAggregationService.getDashboardReport(reportId);
    }

}
