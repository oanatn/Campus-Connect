package com.oana.campusconnect.repositories.jdbc;


import com.oana.campusconnect.models.User;
import com.oana.campusconnect.repositories.UserRepository;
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
public class JdbcUserRepository implements UserRepository {
    private final JdbcTemplate jdbc;

    public JdbcUserRepository (JdbcTemplate j) {
        this.jdbc=j;
    }

    private User mapUser(ResultSet rs, int rowNum) throws SQLException {
        User u=new User(
                rs.getLong("id"),
                rs.getString("username"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getString("study_program"),
                rs.getTimestamp("created_at").toLocalDateTime(),
                rs.getInt("role")
        );
        return u;
    }

    @Override
    public User save(User user) {
String sql="INSERT INTO users (username, email, password, study_program, created_at, role) VALUES (?, ?, ?, ?, now(), ?)";
        KeyHolder keyHolder=new GeneratedKeyHolder();
jdbc.update(con -> {
    PreparedStatement ps=con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
    ps.setString(1, user.getUsername());
    ps.setString(2, user.getEmail());
    ps.setString(3, user.getPassword());
    ps.setString(4, user.getStudyProgram());
    ps.setInt(5, user.getRole());
    return ps;
}, keyHolder);
long generatedId=keyHolder.getKey().longValue();
user.setID(generatedId);
return user;
    }

    @Override
    public Optional<User> findById(long x) {
String sql="SELECT * FROM users WHERE id=?";
List<User> users=jdbc.query(sql, this::mapUser, x);
return users.stream().findFirst();
    }

    @Override
    public Optional<User> findByUsername(String name) {
        String sql="SELECT * FROM users WHERE username=?";
        List<User> users=jdbc.query(sql, this::mapUser, name);
        return users.stream().findFirst();
    }

    @Override
    public void delete(long id) {
        String sql="DELETE FROM users WHERE id=?";
        jdbc.update(sql, id);
    }

    @Override
    public List<User> findAll() {
        String sql="SELECT * FROM users";
        return jdbc.query(sql, this::mapUser);
    }
}

