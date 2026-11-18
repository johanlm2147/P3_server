package com.cassconnect.server.controller;

import com.cassconnect.server.entity.FollowGroup;
import com.cassconnect.server.repository.FollowGroupRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/followgroup")
@CrossOrigin(origins = "http://localhost:5173")
public class FollowGroupController {

    private final FollowGroupRepository repo;

    public FollowGroupController(FollowGroupRepository repo) {
        this.repo = repo;
    }

    // A user follows a group
    @PostMapping
    public FollowGroup createFollowGroup(@RequestBody FollowGroup followGroup) {
        return repo.save(followGroup);
    }

    // Gets follow group by ID
    @GetMapping("/{id}")
    public FollowGroup getFollowGroupById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Follow group not found"));
    }

    // Gets all followers of a group
    @GetMapping("/group/{groupId}")
    public List<FollowGroup> getFollowersByGroup(@PathVariable Long groupId) {
        return repo.findByGroupGroupId(groupId);
    }

    // Gets all groups a user follows
    @GetMapping("/user/{userId}")
    public List<FollowGroup> getFollowedGroupsByUser(@PathVariable Long userId) {
        return repo.findByUserUserId(userId);
    }

    //A user unfollows a group
    @DeleteMapping("/{id}")
    public void deleteFollowGroup(@PathVariable Long id) {
        repo.deleteById(id);
    }

}