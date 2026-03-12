package com.projecthub.backend.service;

import com.projecthub.backend.entity.User;
import com.projecthub.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User saveOrUpdateUser(String name, String email, String profilePicture) {
        Optional<User> existingUser = userRepository.findByEmail(email);
        if (existingUser.isPresent()) {
            User user = existingUser.get();
            user.setName(name);
            user.setProfilePicture(profilePicture);
            return userRepository.save(user);
        } else {
            User newUser = User.builder()
                    .name(name)
                    .email(email)
                    .profilePicture(profilePicture)
                    .build();
            return userRepository.save(newUser);
        }
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
