package com.oana.campusconnect.repositories;

import com.oana.campusconnect.models.Message;

import java.util.List;

public interface MessageRepository {
    public void save(Message m);
    /**
     * Returns all messages between two users (both directions) ordered by sent time.
     */
    public List<Message> findConversation(long userAId, long userBId);

    /**
     * Returns a distinct list of user IDs that have exchanged at least one message with the given user.
     */
    public List<Long> findConversationPartnerIds(long userId);
}

