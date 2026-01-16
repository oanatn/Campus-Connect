package com.oana.campusconnect.services;

import com.oana.campusconnect.exceptions.NotFoundException;
import com.oana.campusconnect.models.Report;
import com.oana.campusconnect.repositories.ReportRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportService {

    private final ReportRepository reports;
    private final PostService postService;
    private final UserService userService;
    private final CommentService commentService;

    public ReportService(ReportRepository reports,
                         PostService postService,
                         UserService userService,
                         CommentService commentService) {
        this.reports = reports;
        this.postService = postService;
        this.userService = userService;
        this.commentService = commentService;
    }

    public Report createReport(long senderId,
                               String targetType,
                               long targetId,
                               String reason) throws NotFoundException {

        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("Reason must not be empty.");
        }

        if (targetType == null) {
            throw new IllegalArgumentException("Target type required.");
        }

        targetType = targetType.toUpperCase();

        switch (targetType) {
            case "POST" -> {
                postService.findById(targetId)
                        .orElseThrow(() -> new RuntimeException("Post not found"));
            }
            case "USER" -> {
                userService.getById(targetId);
            }
            case "COMMENT" -> {
                commentService.findById(targetId);
                                    }
            default ->
                    throw new IllegalArgumentException("Invalid target type. Expected USER, POST or COMMENT.");
        }

        Report report = new Report(
                0,
                senderId,
                targetType,
                targetId,
                reason,
                "OPEN",
                LocalDateTime.now()
        );

        return reports.save(report);
    }

    public List<Report> getAllReports() {
        return reports.findAll();
    }

    public Report getReport(long id) {
        return reports.findById(id)
                .orElseThrow(() -> new RuntimeException("Report not found"));
    }

    public void updateStatus(long reportId, String newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        newStatus = newStatus.toUpperCase();

        if (!(newStatus.equals("OPEN") ||
                newStatus.equals("RESOLVED") ||
                newStatus.equals("DISMISSED"))) {
            throw new IllegalArgumentException("Invalid status value");
        }

        // ensure report exists first
        reports.findById(reportId)
                .orElseThrow(() -> new RuntimeException("Report not found"));

        reports.updateStatus(reportId, newStatus);
    }
}
