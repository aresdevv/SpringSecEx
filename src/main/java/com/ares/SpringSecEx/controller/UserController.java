package com.ares.SpringSecEx.controller;

import com.ares.SpringSecEx.model.User;
import com.ares.SpringSecEx.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    // public UserController(UserService userService, PasswordEncoder passwordEncoder) {
    //   this.userService = userService;
    //   this.passwordEncoder = passwordEncoder;
    // }

    @PostMapping("/register")
    public User getUser(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userService.register(user);
    }
}
