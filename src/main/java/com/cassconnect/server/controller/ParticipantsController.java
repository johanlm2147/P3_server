package com.cassconnect.server.controller;

import com.cassconnect.server.entity.Participants.Participants;
import com.cassconnect.server.repository.ParticipantsRepository;
import org.springframework.web.bind.annotation.*;
import com.cassconnect.server.repository.UserRepository;
import com.cassconnect.server.repository.ActivityRepository;
import com.cassconnect.server.entity.User;
import com.cassconnect.server.entity.Activity;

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




}