package com.projecthub.backend.controller;

import com.projecthub.backend.entity.User;
import com.projecthub.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/me")
    public User getLoggedInUser(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) return null;
        String email = principal.getAttribute("email");
        return userService.findByEmail(email).orElse(null);
    }
}
