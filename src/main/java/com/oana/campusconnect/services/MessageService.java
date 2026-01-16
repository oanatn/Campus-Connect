package com.oana.campusconnect.services;

import com.oana.campusconnect.models.Message;
import com.oana.campusconnect.repositories.MessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {
    private final MessageRepository rep;

    public MessageService(MessageRepository r) {
        this.rep=r;
    }

public Message sendMessage(long senderID, long receiverID, String content) {
        if (content.isBlank())
            throw new IllegalArgumentException("The message field must not be empty.");
    Message m=new Message(0, senderID, receiverID, content, LocalDateTime.now());
    rep.save(m);
    return m;
}

public List<Message> showConversation(long sender, long receiver) {
        return rep.findConversation(sender, receiver);
}

public List<Long> conversationPartnerIds(long userId) {
        return rep.findConversationPartnerIds(userId);
}

}

