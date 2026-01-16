package com.oana.campusconnect.repositories.jdbc;

import com.oana.campusconnect.models.Message;
import com.oana.campusconnect.repositories.MessageRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class JdbcMessageRepository implements MessageRepository {
    private final JdbcTemplate jdbc;

    public JdbcMessageRepository(JdbcTemplate j) {
        this.jdbc=j;
    }

    private Message mapMessage(ResultSet rs, int rowNum) throws SQLException {
        return new Message(
                rs.getLong("id"),
                rs.getLong("sender_id"),
                rs.getLong("receiver_id"),
                rs.getString("content"),
                rs.getTimestamp("sent_at").toLocalDateTime()
        );
    }

    @Override
    public void save(Message m) {
        String sql="INSERT INTO messages (sender_id, receiver_id, content, sent_at) VALUES (?, ?, ?, now())";
        jdbc.update(sql, m.getSenderID(), m.getReceiverID(), m.getContent());
    }

    @Override
    public List<Message> findConversation(long userAId, long userBId) {
        String sql="SELECT * FROM messages WHERE (sender_id=? AND receiver_id=?) OR (sender_id=? AND receiver_id=?) ORDER BY sent_at ASC, id ASC";
        return jdbc.query(sql, this::mapMessage, userAId, userBId, userBId, userAId);
    }

    @Override
    public List<Long> findConversationPartnerIds(long userId) {
        String sql = "SELECT DISTINCT CASE WHEN sender_id=? THEN receiver_id ELSE sender_id END AS partner_id " +
                "FROM messages WHERE sender_id=? OR receiver_id=? " +
                "ORDER BY partner_id";
        return jdbc.query(sql, (rs, rowNum) -> rs.getLong("partner_id"), userId, userId, userId);
    }
}

