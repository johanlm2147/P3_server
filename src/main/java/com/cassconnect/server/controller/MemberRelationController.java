package com.cassconnect.server.controller;

import com.cassconnect.server.entity.Groups;
import com.cassconnect.server.entity.MemberRelation.MemberRelation;
import com.cassconnect.server.entity.User;
import com.cassconnect.server.repository.MemberRelationRepository;
import com.cassconnect.server.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memberrelation")
@CrossOrigin(origins = "http://localhost:5173")
public class MemberRelationController {

    private final MemberRelationRepository repo;
    private final UserRepository userRepo;

    public MemberRelationController(MemberRelationRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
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

    // What the notification tray needs for each group invitation
    public record GroupInvitation(Groups group, String role) {}

    // Finds the logged-in user from the session
    private User currentUser(Authentication authentication) {
        return userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Finds the logged-in user's pending invitation to a group
    private MemberRelation findInvitation(User user, Long groupId) {
        return repo.findByUserUserIdAndGroupGroupId(user.getUserId(), groupId)
                .filter(relation -> "Invited".equals(relation.getRole()))
                .orElse(null);
    }

    // GET /api/memberrelation/invitations
    // Gets all pending group invitations for the logged-in user
    @GetMapping("/invitations")
    public List<GroupInvitation> getInvitations(Authentication authentication) {
        User user = currentUser(authentication);
        return repo.findByUserUserId(user.getUserId()).stream()
                .filter(relation -> "Invited".equals(relation.getRole()))
                .map(relation -> new GroupInvitation(relation.getGroup(), relation.getRole()))
                .toList();
    }

    // PUT /api/memberrelation/5/accept
    // Accepts an invitation: role Invited to Member
    @PutMapping("/{groupId}/accept")
    @Transactional
    public ResponseEntity<Void> acceptInvitation(@PathVariable Long groupId, Authentication authentication) {
        MemberRelation invitation = findInvitation(currentUser(authentication), groupId);
        if (invitation == null) return ResponseEntity.notFound().build();

        invitation.setRole("Member");
        repo.save(invitation);
        return ResponseEntity.noContent().build();
    }

    // DELETE /api/memberrelation/5/decline
    // Declines an invitation: removes the user's relation to the group
    @DeleteMapping("/{groupId}/decline")
    @Transactional
    public ResponseEntity<Void> declineInvitation(@PathVariable Long groupId, Authentication authentication) {
        MemberRelation invitation = findInvitation(currentUser(authentication), groupId);
        if (invitation == null) return ResponseEntity.notFound().build();

        repo.delete(invitation);
        return ResponseEntity.noContent().build();
    }

}
