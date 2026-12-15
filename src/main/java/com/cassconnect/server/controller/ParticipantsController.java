package com.cassconnect.server.controller;

import com.cassconnect.server.entity.Participants.Participants;
import com.cassconnect.server.repository.ParticipantsRepository;
import org.springframework.web.bind.annotation.*;
import com.cassconnect.server.repository.UserRepository;
import com.cassconnect.server.repository.ActivityRepository;
import com.cassconnect.server.entity.User;
import com.cassconnect.server.entity.Activity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RestController
@RequestMapping("/api/participants")
@CrossOrigin(origins = "http://localhost:5173")
public class ParticipantsController {

    private final ParticipantsRepository repo;
    private final UserRepository userRepo;
    private final ActivityRepository activityRepo;

    public ParticipantsController(
            ParticipantsRepository repo,
            UserRepository userRepo,
            ActivityRepository activityRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
        this.activityRepo = activityRepo;
    }

    //    POST  Tilføjer en bruger til en aktivitet
    @PostMapping
    public Participants create(
            @RequestParam Long userId,
            @RequestParam Long activityId,
            @RequestParam String role) {

        //Kontrollerer at brugeren findes
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        //Kontrollerer at aktiviteten findes
        Activity activity = activityRepo.findById(activityId)
                .orElseThrow(() -> new RuntimeException("Activity not found"));

        //Opretter relationen
        Participants participant = new Participants();
        participant.setUser(user);
        participant.setActivity(activity);
        participant.setRole(role);

        return repo.save(participant);
    }


    //GET   Henter alle deltagere til en bestemt aktivitet
    //GET /api/participants/activity/5
    @GetMapping("/activity/{activityId}")
    public List<Participants> getAllParticipants(@PathVariable Long activityId) {
        return repo.findByActivity_ActivityId(activityId);
    }

    //GET Henter alle aktiviteter, en bruger deltager i
    //GET /api/participants/user/1
    @GetMapping("/user/{userId}")
    public List<Activity> getAllActivities_ByUser(@PathVariable Long userId) {
        return repo.findByUser_UserId(userId)
                .stream()
                .map(Participants::getActivity)
                .toList();
    }


    // Delete Fjerner en bruger fra en aktivitet
    @DeleteMapping ("/{userId}/{activityId}")
    public void removeParticipant(
            @PathVariable Long userId,
            @PathVariable Long activityId) {

        repo.deleteByUser_UserIdAndActivity_ActivityId(userId, activityId);
    }

    // What the notification tray needs for each invitation
    public record Invitation(Activity activity, String role) {}

    // Finds the logged-in user from the session
    private User currentUser(Authentication authentication) {
        return userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Finds the logged-in user's pending invitation to an activity
    private Participants findInvitation(User user, Long activityId) {
        return repo.findByUser_UserId(user.getUserId()).stream()
                .filter(p -> p.getActivity().getActivityId().equals(activityId)
                        && "invited".equals(p.getStatus()))
                .findFirst()
                .orElse(null);
    }

    // GET /api/participants/invitations
    // Gets all pending invitations for the logged-in user
    @GetMapping("/invitations")
    public List<Invitation> getInvitations(Authentication authentication) {
        User user = currentUser(authentication);
        return repo.findByUser_UserId(user.getUserId()).stream()
                .filter(p -> "invited".equals(p.getStatus()))
                .map(p -> new Invitation(p.getActivity(), p.getRole()))
                .toList();
    }

    // PUT /api/participants/5/accept
    // Accepts an invitation: status invited to accepted
    @PutMapping("/{activityId}/accept")
    @Transactional
    public ResponseEntity<Void> accept(@PathVariable Long activityId, Authentication authentication) {
        Participants invitation = findInvitation(currentUser(authentication), activityId);
        if (invitation == null) return ResponseEntity.notFound().build();

        invitation.setStatus("accepted");
        repo.save(invitation);
        return ResponseEntity.noContent().build();
    }

    //   Post Going
    @PostMapping("/{activityId}/going")
    @Transactional
    public ResponseEntity<Void> going(
            @PathVariable Long activityId,
            Authentication authentication) {

        //Kontrollerer at brugeren findes
        User user = currentUser(authentication);

        //Kontrollerer at aktiviteten findes
        Activity activity = activityRepo.findById(activityId)
                .orElseThrow(() -> new RuntimeException("Activity not found"));

        Participants existing = repo.findByUser_UserId(user.getUserId()).stream()
                .filter(p -> p.getActivity().getActivityId().equals(activityId))
                .findFirst()
                .orElse(null);

        if (existing != null) {

            // Organisers and co-organisers should keep their roles
            if ("organiser".equalsIgnoreCase(existing.getRole())
                    || "co-organiser".equalsIgnoreCase(existing.getRole())) {
                return ResponseEntity.noContent().build();
            }

            // Accept an existing invitation
            if ("invited".equalsIgnoreCase(existing.getStatus())) {
                existing.setStatus("accepted");
                repo.save(existing);
            }

            return ResponseEntity.noContent().build();
        }

        //Opretter relationen
        Participants participant = new Participants();
        participant.setUser(user);
        participant.setActivity(activity);
        participant.setRole("Member");
        participant.setStatus("accepted");

        repo.save(participant);

        return ResponseEntity.noContent().build();
    }

    // GET /api/participants/5/going
    // Checks whether the logged-in user is going to an activity
    @GetMapping("/{activityId}/going")
    public boolean isGoing(
            @PathVariable Long activityId,
            Authentication authentication) {

        User user = currentUser(authentication);

        return repo.findByUser_UserId(user.getUserId()).stream()
                .anyMatch(p ->
                        p.getActivity().getActivityId().equals(activityId)
                                && "Member".equalsIgnoreCase(p.getRole())
                                && "accepted".equalsIgnoreCase(p.getStatus())
                );
    }

    //   Post Delete Going
    @DeleteMapping("/{activityId}/going")
    @Transactional
    public ResponseEntity<Void> cancelGoing(
            @PathVariable Long activityId,
            Authentication authentication) {

        //Kontrollerer at brugeren findes
        User user = currentUser(authentication);

        Participants existing = repo.findByUser_UserId(user.getUserId()).stream()
                .filter(p -> p.getActivity().getActivityId().equals(activityId))
                .findFirst()
                .orElse(null);
        //only remove the relation if the user is a Member
        if (existing != null && "Member".equalsIgnoreCase(existing.getRole())) {
            repo.delete(existing);
        }

        return ResponseEntity.noContent().build();
    }

    // DELETE /api/participants/5/decline
    // Declines an invitation: removes the user from the activity's participants
    @DeleteMapping("/{activityId}/decline")
    @Transactional
    public ResponseEntity<Void> decline(@PathVariable Long activityId, Authentication authentication) {
        Participants invitation = findInvitation(currentUser(authentication), activityId);
        if (invitation == null) return ResponseEntity.notFound().build();

        repo.delete(invitation);
        return ResponseEntity.noContent().build();
    }
}

