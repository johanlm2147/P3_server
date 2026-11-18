package com.cassconnect.server.controller;

import com.cassconnect.server.entity.MemberRelation;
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

    // Gets  member relation by ID
    @GetMapping("/{id}")
    public MemberRelation getMemberRelationById(@PathVariable Long id) {
        return repo.findById(id)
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

    //PUT   /api/memberrelation/{id}  Updates the role of a member
    @PutMapping("/{id}")
    public MemberRelation updateMemberRelation(@PathVariable Long id, @RequestBody MemberRelation updatedMemberRelation) {
        MemberRelation memberRelation = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Member relation not found"));

        memberRelation.setRole(updatedMemberRelation.getRole());

        return repo.save(memberRelation);
    }

    //DELETE /api/memberrelation/{id}  Removes a user from a group
    @DeleteMapping("/{id}")
    public void deleteMemberRelation(@PathVariable Long id) {
        repo.deleteById(id);
    }

}