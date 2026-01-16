package com.oana.campusconnect.controllers;

import com.oana.campusconnect.dto.CreateReportRequest;
import com.oana.campusconnect.exceptions.NotFoundException;
import com.oana.campusconnect.models.Report;
import com.oana.campusconnect.security.SecurityUser;
import com.oana.campusconnect.services.ReportService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reports;

    public ReportController(ReportService reports) {
        this.reports = reports;
    }

    @PostMapping
    public Report create(@RequestBody CreateReportRequest req,
                         @AuthenticationPrincipal SecurityUser principal) throws NotFoundException {

        long senderId = principal.getDomainUser().getID();

        return reports.createReport(
                senderId,
                req.targetType,
                req.targetId,
                req.reason
        );
    }
}
