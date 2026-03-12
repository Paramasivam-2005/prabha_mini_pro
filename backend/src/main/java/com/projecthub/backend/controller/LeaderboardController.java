package com.projecthub.backend.controller;

import com.projecthub.backend.entity.Project;
import com.projecthub.backend.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/leaderboard")
public class LeaderboardController {

    @Autowired
    private ProjectService projectService;

    @GetMapping
    public List<Project> getLeaderboard() {
        return projectService.getLeaderboard();
    }
}
