package org.example.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.dto.CityCount;
import org.example.entity.Profile;
import org.example.entity.User;
import org.example.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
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
}
