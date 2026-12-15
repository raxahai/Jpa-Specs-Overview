package org.example.service;

import org.example.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class NPlusOneService {
    private final UserRepository userRepository;

    public NPlusOneService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void pageWithFetch() {
        userRepository.pageWithPosts(PageRequest.of(0, 2))
                .forEach(u -> {
                    System.out.print(">> " + u.getName() + ": ");
                    u.getPosts().forEach(System.out::println);
                });
    }

    public void pageThenPosts() {
        userRepository.findAll(PageRequest.of(0, 2, Sort.by("name")))
                .forEach(u -> System.out.println(">> " + u.getName() + ": " + u.getPosts().size()));
    }

    public void twoStepPage() {
        Page<Long> ids = userRepository.pageUserIds(PageRequest.of(0, 2));
        userRepository.findWithPostsByIds(ids.getContent())
                .forEach(u -> System.out.println(">> " + u.getName() + ": " + u.getPosts().size()));
    }
}
