package org.example.service;

import jakarta.annotation.Nonnull;
import org.example.entity.Post;
import org.example.entity.Tag;
import org.example.entity.User;
import org.example.repository.PostRepository;
import org.example.repository.TagRepository;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class PostService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final TagRepository tagRepository;

    public PostService(UserRepository userRepository, PostRepository postRepository, TagRepository tagRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
        this.tagRepository = tagRepository;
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

    @Transactional
    public void createPostWithTags(User user, String title, Long... tagIds) {
        List<Tag> tags = tagRepository.findAllById(List.of(tagIds));
        if (tags.isEmpty()) throw new RuntimeException("Empty tags");
        Post p = new Post(title, user);
        p.setTags(new HashSet<>(tags));
        postRepository.save(p);
    }

    @Transactional(readOnly = true)
    public List<Post> findAllWithTags() {
        return postRepository.findAllWithTagsBy();
    }

    public void delete(Long id) {
        postRepository.deleteById(id);
    }
}
