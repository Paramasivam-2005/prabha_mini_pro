package com.projecthub.backend.service;

import com.projecthub.backend.entity.Project;
import com.projecthub.backend.entity.Rating;
import com.projecthub.backend.entity.User;
import com.projecthub.backend.repository.ProjectRepository;
import com.projecthub.backend.repository.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class RatingService {
    @Autowired
    private RatingRepository ratingRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Transactional
    public Rating rateProject(Project project, User user, int ratingValue) {
        // Prevent self-rating
        if (project.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You cannot rate your own project");
        }

        Optional<Rating> existingRating = ratingRepository.findByProjectAndUser(project, user);
        Rating rating;
        if (existingRating.isPresent()) {
            rating = existingRating.get();
            rating.setRatingValue(ratingValue);
        } else {
            rating = Rating.builder()
                    .project(project)
                    .user(user)
                    .ratingValue(ratingValue)
                    .build();
        }
        
        Rating savedRating = ratingRepository.save(rating);
        updateProjectAverageRating(project);
        return savedRating;
    }

    private void updateProjectAverageRating(Project project) {
        List<Rating> ratings = ratingRepository.findByProject(project);
        double average = ratings.stream()
                .mapToInt(Rating::getRatingValue)
                .average()
                .orElse(0.0);
        project.setRatingAverage(average);
        projectRepository.save(project);
    }

    public List<Rating> getProjectRatings(Project project) {
        return ratingRepository.findByProject(project);
    }
}
