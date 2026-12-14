package org.example.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.dto.CityCount;
import org.example.entity.Post;
import org.example.entity.Profile;
import org.example.entity.Tag;
import org.example.entity.User;
import org.example.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PostService postService;

    public UserService(UserRepository userRepository, PostService postService) {
        this.userRepository = userRepository;
        this.postService = postService;
    }

    public User find(Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    public List<User> findAllUsers(Sort sort) {
        return userRepository.findAll(sort);
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow();

    }

    public Page<User> findByCity(String city) {
        return userRepository.findByCity(city, PageRequest.of(0, 5));
    }

    public List<CityCount> groupUsersByCity() {
        return userRepository.groupUsersByCity();

    }

    public User createUserWithProfile(String email, String name, String city, String bio) {
        User user = new User(email, name, city);
        Profile profile = new Profile(bio);
        user.setProfile(profile);
        profile.setUser(user);
        return userRepository.save(user);
    }

    public User save(User u) {
        System.out.println("Resource persist starts");
        User saved = userRepository.save(u);
        System.out.println("Transaction committed");
        return saved;
    }

    @Transactional
    public void delete(Long userId) {
        userRepository.deleteById(userId);
    }

    public User createUserWithProfileWithPostWithTags(String email, String name, String city, String bio,
                                                      String title) {
        User user = new User(email, name, city);
        Profile profile = new Profile(bio);
        user.setProfile(profile);
        profile.setUser(user);
        Post post = new Post(title);
        user.addPost(post);
        Tag tag = new Tag("Initial");
        post.setTag(tag);
        return userRepository.save(user);
    }
}
