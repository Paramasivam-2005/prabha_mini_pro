package com.projecthub.backend.controller;

import com.projecthub.backend.entity.Project;
import com.projecthub.backend.entity.Rating;
import com.projecthub.backend.entity.User;
import com.projecthub.backend.service.ProjectService;
import com.projecthub.backend.service.RatingService;
import com.projecthub.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/projects")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @Autowired
    private ProjectService projectService;

    @Autowired
    private UserService userService;

    private User getCurrentUser(OAuth2User principal) {
        String email = principal.getAttribute("email");
        return userService.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping("/{id}/rate")
    public Rating rateProject(@PathVariable Long id, @RequestBody Map<String, Integer> payload, @AuthenticationPrincipal OAuth2User principal) {
        Project project = projectService.getProjectById(id).orElseThrow(() -> new RuntimeException("Project not found"));
        int ratingValue = payload.get("ratingValue");
        return ratingService.rateProject(project, getCurrentUser(principal), ratingValue);
    }

    @GetMapping("/{id}/ratings")
    public List<Rating> getProjectRatings(@PathVariable Long id) {
        Project project = projectService.getProjectById(id).orElseThrow(() -> new RuntimeException("Project not found"));
        return ratingService.getProjectRatings(project);
    }
}
