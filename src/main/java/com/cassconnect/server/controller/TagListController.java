package com.cassconnect.server.controller;

import com.cassconnect.server.entity.TagList;
import com.cassconnect.server.repository.TagListRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/taglist")
@CrossOrigin(origins = "http://localhost:5173")
public class TagListController {

    private final TagListRepository repo;

    public TagListController(TagListRepository repo) {
        this.repo = repo;
    }

    // Creates new tag
    @PostMapping
    public TagList createTag(@RequestBody TagList tag) {
        return repo.save(tag);
    }

    // Gets all tags
    @GetMapping
    public List<TagList> getAllTags() {
        return repo.findAll();
    }

    // Gets tag by ID
    @GetMapping("/{id}")
    public TagList getTagById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Tag not found"));
    }

    // Updates existing tag
    @PutMapping("/{id}")
    public TagList updateTag(@PathVariable Long id, @RequestBody TagList updatedTag) {
        TagList tag = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Tag not found"));

        tag.setTitle(updatedTag.getTitle());

        return repo.save(tag);
    }

}