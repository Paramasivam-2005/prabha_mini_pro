package com.projecthub.backend.service;

import com.projecthub.backend.entity.Project;
import com.projecthub.backend.entity.User;
import com.projecthub.backend.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {
    @Autowired
    private ProjectRepository projectRepository;

    public Project createProject(Project project, User user) {
        project.setUser(user);
        return projectRepository.save(project);
    }

    public List<Project> getMyProjects(User user) {
        return projectRepository.findByUser(user);
    }

    public Page<Project> getPublicProjects(Pageable pageable) {
        return projectRepository.findByIsPublicTrue(pageable);
    }

    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    public Project updateProject(Project existingProject, Project newDetails) {
        existingProject.setTitle(newDetails.getTitle());
        existingProject.setDescription(newDetails.getDescription());
        existingProject.setTechStack(newDetails.getTechStack());
        existingProject.setGithubLink(newDetails.getGithubLink());
        existingProject.setDocumentation(newDetails.getDocumentation());
        existingProject.setPublic(newDetails.isPublic());
        return projectRepository.save(existingProject);
    }

    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    public Project toggleVisibility(Project project) {
        project.setPublic(!project.isPublic());
        return projectRepository.save(project);
    }

    public List<Project> getLeaderboard() {
        return projectRepository.findTopProjects();
    }
}
