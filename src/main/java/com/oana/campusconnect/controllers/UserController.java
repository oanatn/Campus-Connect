package com.oana.campusconnect.controllers;

import com.oana.campusconnect.dto.UserSummaryResponse;
import com.oana.campusconnect.exceptions.NotFoundException;
import com.oana.campusconnect.models.User;
import com.oana.campusconnect.services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService users;

    public UserController(UserService u) {
        this.users=u;
    }

    @GetMapping("/{id}")
    public UserSummaryResponse byId(@PathVariable long id) throws NotFoundException {
        User u = users.getById(id);
        return new UserSummaryResponse(u);
    }

    @GetMapping("/by-username")
    public UserSummaryResponse byUsername(@RequestParam String username) throws NotFoundException {
        User u = users.getByUsername(username);
        return new UserSummaryResponse(u);
    }
}
