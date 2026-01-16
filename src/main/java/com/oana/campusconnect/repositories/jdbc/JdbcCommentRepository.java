package com.oana.campusconnect.repositories.jdbc;

import com.oana.campusconnect.models.Comment;
import com.oana.campusconnect.repositories.CommentRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcCommentRepository implements CommentRepository {
    private final JdbcTemplate jdbc;

    public JdbcCommentRepository(JdbcTemplate j) {
        this.jdbc=j;
    }

    private Comment mapComment(ResultSet rs, int rowNum) throws SQLException {
        return new Comment(
                rs.getLong("id"),
                rs.getLong("author_id"),
                rs.getLong("post_id"),
                rs.getString("content"),
                rs.getTimestamp("created_at").toLocalDateTime(),
                rs.getTimestamp("updated_at").toLocalDateTime()
        );
    }

    @Override
    public Comment save(Comment c) {
        String sql="INSERT INTO comments (author_id, post_id, content, created_at, updated_at) VALUES (?, ?, ?, now(), now())";
        KeyHolder keyHolder=new GeneratedKeyHolder();
        jdbc.update(con -> {
            PreparedStatement ps=con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, c.getAuthorID());
            ps.setLong(2, c.getPostID());
            ps.setString(3, c.getContent());
            return ps;
        }, keyHolder);
        long generatedId=keyHolder.getKey().longValue();
        c.setID(generatedId);
        return c;
    }

    @Override
    public List<Comment> findCommentsByPost(long postId) {
        String sql="SELECT * FROM comments WHERE post_id=? ORDER BY created_at ASC";
        return jdbc.query(sql, this::mapComment, postId);
    }

    @Override
    public void delete(long id) {
        String sql="DELETE FROM comments WHERE id=?";
        jdbc.update(sql, id);
    }

    @Override
    public Optional<Comment> findById(long x) {
        String sql="SELECT * FROM comments WHERE id=?";
        List<Comment> comments=jdbc.query(sql, this::mapComment, x);
        return comments.stream().findFirst();
    }

    @Override
    public void update(Comment c) {
        String sql="UPDATE comments SET content=?, updated_at=now() WHERE id=?";
jdbc.update(sql, c.getContent(), c.getID());
    }
}

