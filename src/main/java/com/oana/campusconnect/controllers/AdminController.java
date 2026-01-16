package com.oana.campusconnect.controllers;

import com.oana.campusconnect.models.Report;
import com.oana.campusconnect.services.ReportService;
import com.oana.campusconnect.services.PostService;
import com.oana.campusconnect.services.CommentService;
import com.oana.campusconnect.services.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final ReportService reports;
    private final UserService users;
    private final PostService posts;
    private final CommentService comments;

    public AdminController(ReportService reports,
                           UserService users,
                           PostService posts,
                           CommentService comments) {
        this.reports = reports;
        this.users = users;
        this.posts = posts;
        this.comments = comments;
    }

    @GetMapping("/reports")
    public List<Report> getAllReports() {
        return reports.getAllReports();
    }

    @PutMapping("/reports/{id}")
    public void updateReportStatus(@PathVariable long id,
                                   @RequestParam String status) {
        reports.updateStatus(id, status);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable long id) {
        users.delete(id, true);
    }

    @DeleteMapping("/posts/{id}")
    public void deletePost(@PathVariable long id) {
        posts.deletePost(id, -1, true);
    }

    @DeleteMapping("/comments/{id}")
    public void deleteComment(@PathVariable long id) {
        comments.deleteComment(id, -1, true);
    }
}
