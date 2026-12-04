package com.cassconnect.server.controller;

import com.cassconnect.server.entity.Activity;
import com.cassconnect.server.entity.Groups;
import com.cassconnect.server.repository.GroupsRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
@CrossOrigin(origins = "http://localhost:5173")
public class GroupsController {

    private final GroupsRepository repo;

    public GroupsController(GroupsRepository repo) {
        this.repo = repo;
    }

    // Creates new group
    @PostMapping
    public Groups createGroup(@RequestBody Groups group) {
        return repo.save(group);
    }

    // Gets Group by ID
    @GetMapping("/{id}")
    public Groups getGroupById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Group not found"));
    }

    // Gets all groups for an information entry
    @GetMapping("/information/{informationId}")
    public List<Groups> getGroupsByInformation(@PathVariable Long informationId) {
        return repo.findByInformationInformationId(informationId);
    }

    // Updates existing group
    @PutMapping("/{id}")
    public Groups updateGroup(@PathVariable Long id, @RequestBody Groups updatedGroup) {
        Groups group = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        group.setVerification(updatedGroup.isVerification());

        return repo.save(group);
    }

    @GetMapping
    public List<Groups> getAllGroups() {
        return repo.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<Groups> getGroupsByUser(@PathVariable Long userId) {
        return repo.findGroupsByUserId(userId);
    }

}