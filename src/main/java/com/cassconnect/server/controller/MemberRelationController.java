package com.cassconnect.server.controller;

import com.cassconnect.server.entity.MemberRelation.MemberRelation;
import com.cassconnect.server.repository.MemberRelationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memberrelation")
@CrossOrigin(origins = "http://localhost:5173")
public class MemberRelationController {

    private final MemberRelationRepository repo;

    public MemberRelationController(MemberRelationRepository repo) {
        this.repo = repo;
    }

    // Adds a user to a group
    @PostMapping
    public MemberRelation createMemberRelation(@RequestBody MemberRelation memberRelation) {
        return repo.save(memberRelation);
    }

    // Gets one member relation by user and group
    @GetMapping("/user/{userId}/group/{groupId}")
    public MemberRelation getMemberRelation(@PathVariable Long userId, @PathVariable Long groupId) {
        return repo.findByUserUserIdAndGroupGroupId(userId, groupId)
                .orElseThrow(() -> new RuntimeException("Member relation not found"));
    }

    // Gets all members of a group
    @GetMapping("/group/{groupId}")
    public List<MemberRelation> getMembersByGroup(@PathVariable Long groupId) {
        return repo.findByGroupGroupId(groupId);
    }

    // Gets all groups a user is a member of
    @GetMapping("/user/{userId}")
    public List<MemberRelation> getMembershipsByUser(@PathVariable Long userId) {
        return repo.findByUserUserId(userId);
    }

    // PUT /api/memberrelation/user/{userId}/group/{groupId} - updates the role of a member
    @PutMapping("/user/{userId}/group/{groupId}")
    public MemberRelation updateMemberRelation(@PathVariable Long userId,
                                               @PathVariable Long groupId,
                                               @RequestBody MemberRelation updatedMemberRelation) {
        MemberRelation memberRelation = repo.findByUserUserIdAndGroupGroupId(userId, groupId)
                .orElseThrow(() -> new RuntimeException("Member relation not found"));

        memberRelation.setRole(updatedMemberRelation.getRole());

        return repo.save(memberRelation);
    }

    // DELETE /api/memberrelation/user/{userId}/group/{groupId} - removes a user from a group
    @DeleteMapping("/user/{userId}/group/{groupId}")
    public void deleteMemberRelation(@PathVariable Long userId, @PathVariable Long groupId) {
        MemberRelation memberRelation = repo.findByUserUserIdAndGroupGroupId(userId, groupId)
                .orElseThrow(() -> new RuntimeException("Member relation not found"));
        repo.delete(memberRelation);
    }

}