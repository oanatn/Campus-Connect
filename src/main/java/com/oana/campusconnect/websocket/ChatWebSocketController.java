package com.oana.campusconnect.websocket;

import com.oana.campusconnect.dto.ChatMessage;
import com.oana.campusconnect.dto.ChatMessageResponse;
import com.oana.campusconnect.models.Message;
import com.oana.campusconnect.services.MessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatWebSocketController {
    private final SimpMessagingTemplate template;
    private final MessageService messageService;

    public ChatWebSocketController(SimpMessagingTemplate m, MessageService s) {
        this.template=m;
        this.messageService=s;
    }

    @MessageMapping("/chat.send")
    public void send(ChatMessage msg) {
        Message saved=messageService.sendMessage(msg.senderId, msg.receiverId, msg.content);
        ChatMessageResponse response=new ChatMessageResponse();
        response.id=saved.getID();
        response.senderId=saved.getSenderID();
        response.receiverId= saved.getReceiverID();
        response.content=saved.getContent();
        response.sentAt=saved.getSentAt();
        String convId=conversationId(msg.senderId, msg.receiverId);
        template.convertAndSend("/topic/conversations/"+convId, response);
    }

    private String conversationId(long a, long b) {
        return Math.min(a, b) + "_" + Math.max(a, b);
    }
}

