package com.projecthub.backend.controller;

import com.projecthub.backend.entity.Project;
import com.projecthub.backend.entity.User;
import com.projecthub.backend.service.ProjectService;
import com.projecthub.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private UserService userService;

    private User getCurrentUser(OAuth2User principal) {
        String email = principal.getAttribute("email");
        return userService.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping
    public Project createProject(@RequestBody Project project, @AuthenticationPrincipal OAuth2User principal) {
        return projectService.createProject(project, getCurrentUser(principal));
    }

    @GetMapping("/my")
    public List<Project> getMyProjects(@AuthenticationPrincipal OAuth2User principal) {
        return projectService.getMyProjects(getCurrentUser(principal));
    }

    @GetMapping("/public")
    public Page<Project> getPublicProjects(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return projectService.getPublicProjects(PageRequest.of(page, size));
    }

    @PutMapping("/{id}")
    public Project updateProject(@PathVariable Long id, @RequestBody Project projectDetails, @AuthenticationPrincipal OAuth2User principal) {
        Project existingProject = projectService.getProjectById(id).orElseThrow(() -> new RuntimeException("Project not found"));
        if (!existingProject.getUser().getId().equals(getCurrentUser(principal).getId())) {
            throw new RuntimeException("Unauthorized");
        }
        return projectService.updateProject(existingProject, projectDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteProject(@PathVariable Long id, @AuthenticationPrincipal OAuth2User principal) {
        Project existingProject = projectService.getProjectById(id).orElseThrow(() -> new RuntimeException("Project not found"));
        if (!existingProject.getUser().getId().equals(getCurrentUser(principal).getId())) {
            throw new RuntimeException("Unauthorized");
        }
        projectService.deleteProject(id);
    }

    @PatchMapping("/{id}/visibility")
    public Project toggleVisibility(@PathVariable Long id, @AuthenticationPrincipal OAuth2User principal) {
        Project existingProject = projectService.getProjectById(id).orElseThrow(() -> new RuntimeException("Project not found"));
        if (!existingProject.getUser().getId().equals(getCurrentUser(principal).getId())) {
            throw new RuntimeException("Unauthorized");
        }
        return projectService.toggleVisibility(existingProject);
    }
}
