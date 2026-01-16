package com.oana.campusconnect.repositories;

import com.oana.campusconnect.models.Report;

import java.util.List;
import java.util.Optional;

public interface ReportRepository {
    public Report save(Report report);
    public Optional<Report> findById(long id);
    public List<Report> findAll();
    public void updateStatus(long id, String status);
}

