package com.cassconnect.server.controller;

import com.cassconnect.server.entity.FollowGroup.FollowGroup;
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

    // Gets one follow relation by user and group
    @GetMapping("/user/{userId}/group/{groupId}")
    public FollowGroup getFollowGroup(@PathVariable Long userId, @PathVariable Long groupId) {
        return repo.findByUserUserIdAndGroupGroupId(userId, groupId)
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

    // A user unfollows a group
    @DeleteMapping("/user/{userId}/group/{groupId}")
    public void deleteFollowGroup(@PathVariable Long userId, @PathVariable Long groupId) {
        FollowGroup followGroup = repo.findByUserUserIdAndGroupGroupId(userId, groupId)
                .orElseThrow(() -> new RuntimeException("Follow group not found"));
        repo.delete(followGroup);
    }

}