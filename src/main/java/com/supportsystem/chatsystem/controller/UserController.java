package com.supportsystem.chatsystem.controller;

import com.supportsystem.chatsystem.model.User;
import com.supportsystem.chatsystem.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    // Constructor Injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CREATE USER
    @PostMapping
    public User createUser(@RequestBody User user) {

        return userService.createUser(user);
    }


    // GET ALL USERS
    @GetMapping("/get")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}
