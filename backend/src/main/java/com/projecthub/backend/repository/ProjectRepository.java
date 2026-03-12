package com.projecthub.backend.repository;

import com.projecthub.backend.entity.Project;
import com.projecthub.backend.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByUser(User user);
    
    Page<Project> findByIsPublicTrue(Pageable pageable);
    
    @Query("SELECT p FROM Project p ORDER BY p.ratingAverage DESC")
    List<Project> findTopProjects();
}
