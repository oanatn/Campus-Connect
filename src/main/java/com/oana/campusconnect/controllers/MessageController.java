package com.oana.campusconnect.controllers;


import com.oana.campusconnect.dto.MessageResponse;
import com.oana.campusconnect.dto.UserSummaryResponse;
import com.oana.campusconnect.dto.SendMessageRequest;


import com.oana.campusconnect.exceptions.NotFoundException;
import com.oana.campusconnect.models.User;
import com.oana.campusconnect.security.SecurityUser;
import com.oana.campusconnect.services.MessageService;
import com.oana.campusconnect.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@RestController
@RequestMapping("/messages")
public class MessageController {
    private final MessageService msg;
    private final UserService users;

    public MessageController(MessageService m, UserService u) {
        this.msg=m;
        this.users=u;
    }

    private User safeGetUser(Long id) {
        try {
            return users.getById(id);
        } catch (NotFoundException e) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    e.getMessage()
            );
        }
    }

    @PostMapping
public void send(@RequestBody SendMessageRequest req, @AuthenticationPrincipal SecurityUser principal) {
msg.sendMessage(principal.getDomainUser().getID(), req.receiverId, req.content);
    }

    @GetMapping("/conversation")
public List<MessageResponse> conversation(@RequestParam long senderId, @RequestParam long receiverId) {
return msg.showConversation(senderId, receiverId).stream().map(MessageResponse::new).toList();
    }

    /**
     * Preferred endpoint: derives the sender from the logged-in user.
     */
    @GetMapping("/conversation/{otherUserId}")
    public List<MessageResponse> conversationWith(@PathVariable long otherUserId,
                                                 @AuthenticationPrincipal SecurityUser principal) {
        return msg.showConversation(principal.getDomainUser().getID(), otherUserId)
                .stream().map(MessageResponse::new).toList();
    }

    /**
     * Returns the distinct list of users the current user has exchanged messages with.
     */
    @GetMapping("/partners")
    public List<UserSummaryResponse> partners(@AuthenticationPrincipal SecurityUser principal) {
        long me = principal.getDomainUser().getID();
         return msg.conversationPartnerIds(me)
                    .stream()
                    .map(this::safeGetUser)
                    .map(UserSummaryResponse::new)
                    .toList();
    }

}

