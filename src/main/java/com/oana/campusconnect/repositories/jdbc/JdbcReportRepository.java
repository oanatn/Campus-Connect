package com.oana.campusconnect.repositories.jdbc;

import com.oana.campusconnect.models.Report;
import com.oana.campusconnect.repositories.ReportRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcReportRepository implements ReportRepository {

    private final JdbcTemplate jdbc;

    public JdbcReportRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private Report mapReport(ResultSet rs, int rowNum) throws SQLException {
        return new Report(
                rs.getLong("id"),
                rs.getLong("sender_id"),
                rs.getString("target_type"),
                rs.getLong("target_id"),
                rs.getString("reason"),
                rs.getString("status"),
                rs.getTimestamp("created_at").toLocalDateTime()
        );
    }

    @Override
    public Report save(Report report) {
        String sql = """
            INSERT INTO reports (sender_id, target_type, target_id, reason, status, created_at)
            VALUES (?, ?, ?, ?, 'OPEN', NOW())
        """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, report.getSenderID());
            ps.setString(2, report.getTargetType());
            ps.setLong(3, report.getTargetID());
            ps.setString(4, report.getReason());
            return ps;
        }, keyHolder);

        report.setID(keyHolder.getKey().longValue());
        report.setStatus("OPEN");
        report.setCreatedAt(LocalDateTime.now());

        return report;
    }

    @Override
    public Optional<Report> findById(long id) {
        String sql = "SELECT * FROM reports WHERE id = ?";
        List<Report> list = jdbc.query(sql, this::mapReport, id);
        return list.stream().findFirst();
    }

    @Override
    public List<Report> findAll() {
        String sql = "SELECT * FROM reports ORDER BY created_at DESC";
        return jdbc.query(sql, this::mapReport);
    }

    @Override
    public void updateStatus(long id, String status) {
        String sql = "UPDATE reports SET status = ? WHERE id = ?";
        jdbc.update(sql, status, id);
    }
}
