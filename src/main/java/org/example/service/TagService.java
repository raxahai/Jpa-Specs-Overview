package org.example.service;

import org.example.entity.Tag;
import org.example.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class TagService {
    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public void createTags(String... names) {
        List<Tag> tags = Arrays.stream(names).map(Tag::new).toList();
        tagRepository.saveAll(tags);
    }

    public List<Tag> findAll(){
        return tagRepository.findAll();
    }

    public void delete(Long id) {
        tagRepository.deleteById(id);
    }
}
