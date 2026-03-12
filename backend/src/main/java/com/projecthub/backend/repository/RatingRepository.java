package com.projecthub.backend.repository;

import com.projecthub.backend.entity.Project;
import com.projecthub.backend.entity.Rating;
import com.projecthub.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RatingRepository extends JpaRepository<Rating, Long> {
    Optional<Rating> findByProjectAndUser(Project project, User user);
    List<Rating> findByProject(Project project);
}
