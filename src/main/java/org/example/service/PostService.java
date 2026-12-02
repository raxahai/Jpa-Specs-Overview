package org.example.service;

import org.example.entity.Post;
import org.example.entity.User;
import org.example.repository.PostRepository;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PostService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public PostService(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Transactional
    public Long writePost(Long authorId, String title) {
        User author = userRepository.getReferenceById(authorId);
        return postRepository.save(new Post(title, author)).getId();
    }

    @Transactional
    public Long writePostLoadingAuthor(Long authorId, String title) {
        User author = userRepository.findById(authorId).orElseThrow();
        return postRepository.save(new Post(title, author)).getId();
    }

    @Transactional(readOnly = true)
    public void showPost(Long postId) {
        Post post = postRepository.findById(postId).orElseThrow();
        System.out.println(">> post: " + post.getTitle());
        System.out.println(">> author object: " + post.getAuthor().getClass().getSimpleName());
        System.out.println(">> reading the author's name...");
        System.out.println(">> author: " + post.getAuthor().getName());
    }
}
