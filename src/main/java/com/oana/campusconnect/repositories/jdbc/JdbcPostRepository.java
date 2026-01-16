package com.oana.campusconnect.repositories.jdbc;

import com.oana.campusconnect.models.Post;
import com.oana.campusconnect.repositories.PostRepository;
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
public class JdbcPostRepository implements PostRepository {
    private final JdbcTemplate jdbc;

    public JdbcPostRepository(JdbcTemplate j) {
        this.jdbc=j;
    }

     private Post mapPost(ResultSet rs, int rowNum) throws SQLException {
        return new Post(
                rs.getLong("id"),
                rs.getLong("author_id"),
                rs.getString("title"),
                rs.getString("content"),
                rs.getTimestamp("created_at").toLocalDateTime(),
                rs.getTimestamp("updated_at").toLocalDateTime(),
                rs.getString("subject"),
                rs.getString("category")
        );
     }

    @Override
    public Post save(Post p) {
        String sql="INSERT INTO posts (author_id, title, content, created_at, updated_at, subject, category) VALUES (?, ?, ?, now(), now(), ?, ?)";
        KeyHolder keyHolder=new GeneratedKeyHolder();
        jdbc.update(con -> {
            PreparedStatement ps=con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, p.getAuthorID());
            ps.setString(2, p.getTitle());
            ps.setString(3, p.getContent());
            ps.setString(4, p.getSubject());
            ps.setString(5, p.getCategory());
            return ps;
        }, keyHolder);
        long generatedId=keyHolder.getKey().longValue();
        p.setID(generatedId);
        return p;
    }

    @Override
    public void delete(long id) {
        String sql="DELETE FROM posts WHERE id=?";
        jdbc.update(sql, id);
    }

    @Override
    public Optional<Post> findById(long id) {
        String sql="SELECT * FROM posts WHERE id=?";
        List<Post> posts=jdbc.query(sql, this::mapPost, id);
        return posts.stream().findFirst();
    }

    @Override
    public List<Post> findAllPosts() {
        String sql="SELECT * FROM posts";
        return jdbc.query(sql, this::mapPost);
    }

    @Override
    public List<Post> findByTags(String subject, String category) {
String sql="SELECT * FROM posts WHERE subject=? and category=?";
return jdbc.query(sql, this::mapPost, subject, category);
    }

    @Override
    public Optional<Post> findByTitle(String title) {
        String sql="SELECT * FROM posts WHERE title=?";
        List<Post> posts=jdbc.query(sql, this::mapPost, title);
        return posts.stream().findFirst();
    }

    @Override
    public void update(Post p) {
        String sql="UPDATE posts SET title=?, content=?, updated_at=now() WHERE id=?";
        jdbc.update(sql, p.getTitle(), p.getContent(), p.getID());
    }
}

