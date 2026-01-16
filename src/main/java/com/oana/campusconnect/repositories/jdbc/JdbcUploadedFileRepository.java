package com.oana.campusconnect.repositories.jdbc;

import com.oana.campusconnect.models.UploadedFile;
import com.oana.campusconnect.repositories.UploadedFileRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcUploadedFileRepository implements UploadedFileRepository {

    private final JdbcTemplate jdbc;

    public JdbcUploadedFileRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private UploadedFile mapFile(ResultSet rs, int rowNum) throws SQLException {
        return new UploadedFile(
                rs.getLong("id"),
                rs.getLong("uploader_id"),
                rs.getLong("post_id"),
                rs.getString("file_path"),
                rs.getString("filename"),
                rs.getTimestamp("uploaded_at").toLocalDateTime()
        );
    }

    @Override
    public UploadedFile save(UploadedFile f) {
        String sql ="INSERT INTO uploaded_files (uploader_id, post_id, file_path, filename, uploaded_at) VALUES (?, ?, ?, ?, NOW())";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbc.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, f.getUploaderID());
            ps.setLong(2, f.getPostID());
            ps.setString(3, f.getFilePath());
            ps.setString(4, f.getFilename());
            return ps;
        }, keyHolder);

        f.setID(keyHolder.getKey().longValue());
        f.setUploadedAt(LocalDateTime.now());

        return f;
    }

    @Override
    public Optional<UploadedFile> findById(long id) {
        String sql = "SELECT * FROM uploaded_files WHERE id = ?";
        List<UploadedFile> files = jdbc.query(sql, this::mapFile, id);
        return files.stream().findFirst();
    }

    @Override
    public List<UploadedFile> findByPost(long postId) {
        String sql = "SELECT * FROM uploaded_files WHERE post_id = ?";
        return jdbc.query(sql, this::mapFile, postId);
    }

    @Override
    public void delete(long id) {
        String sql = "DELETE FROM uploaded_files WHERE id = ?";
        jdbc.update(sql, id);
    }
}
