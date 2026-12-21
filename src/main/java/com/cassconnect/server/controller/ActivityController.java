package com.cassconnect.server.controller;

import com.cassconnect.server.entity.Activity;
import com.cassconnect.server.entity.Information;
import com.cassconnect.server.repository.ActivityRepository;
import com.cassconnect.server.repository.InformationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.cassconnect.server.specification.ActivitySpecification;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDate;
import com.cassconnect.server.entity.User;
import com.cassconnect.server.entity.Participants.Participants;
import com.cassconnect.server.repository.InfoPicRepository;
import com.cassconnect.server.repository.InformationTagRepository;
import com.cassconnect.server.repository.FacilityRepository;
import com.cassconnect.server.repository.ParticipantsRepository;
import com.cassconnect.server.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins = "http://localhost:5173")
public class ActivityController {

    private final ActivityRepository repo;
    private final InformationRepository informationRepo;
    private final UserRepository userRepo;
    private final ParticipantsRepository participantsRepo;
    private final InfoPicRepository infoPicRepository;
    private final InformationTagRepository informationTagRepository;
    private final FacilityRepository facilityRepository;


    public ActivityController(ActivityRepository repo,
                              InformationRepository informationRepo,
                              UserRepository userRepo,
                              ParticipantsRepository participantsRepo, InfoPicRepository infoPicRepository, InformationTagRepository informationTagRepository, FacilityRepository facilityRepository) {
        this.repo = repo;
        this.informationRepo = informationRepo;
        this.userRepo = userRepo;
        this.participantsRepo = participantsRepo;
        this.infoPicRepository = infoPicRepository;
        this.informationTagRepository = informationTagRepository;
        this.facilityRepository = facilityRepository;
    }


    /*
    Creates activities and connect the informationID,
    then adds the logged-in user as organiser
     */
    @PostMapping
    @Transactional
    public Activity createActivity(@RequestBody Activity activity, Authentication authentication) {
        // controls that front-end sends ID
        if (activity.getInformation() == null ||
                activity.getInformation().getInformationId() == null) {
            throw new RuntimeException("Information ID is required");

        }
        Long informationId = activity.getInformation().getInformationId();
        // controls that id is in the database
        Information information = informationRepo.findById(informationId)
                .orElseThrow(() -> new RuntimeException("Information not found"));

        activity.setInformation(information);

        // finds the logged-in user from the session
        User creator = userRepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Long> invitedUserIds = activity.getInvitedUserIds();

        Activity saved = repo.save(activity);

        // adds the creator as organiser
        Participants participant = new Participants();
        participant.setUser(creator);
        participant.setActivity(saved);
        participant.setRole("organiser");
        participant.setStatus("accepted");
        participantsRepo.save(participant);

        // adds every invited user as an invited member
        if (invitedUserIds != null) {
            for (Long userId : invitedUserIds) {
                if (userId.equals(creator.getUserId())) continue; // creator is already organiser
                User invitedUser = userRepo.findById(userId)
                        .orElseThrow(() -> new RuntimeException("Invited user not found"));

                Participants invited = new Participants();
                invited.setUser(invitedUser);
                invited.setActivity(saved);
                invited.setRole("Member");
                invited.setStatus("invited");
                participantsRepo.save(invited);
            }
        }

        return saved;
    }



    /*
    Shows all activities
    */
    @GetMapping
    public List<Activity> getAllActivities() {
        return repo.findAll();
    }

    /*
Gets activities based on selected filters
*/
    @GetMapping("/filter")
    public List<Activity> filterActivities(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) List<Long> groupIds,
            @RequestParam(required = false) List<Long> tagIds
    ) {
        Specification<Activity> spec =
                ActivitySpecification.filterActivities(
                        startDate, endDate, location, groupIds, tagIds
                );

        return repo.findAll(spec);
    }


    /*
    Gets activities with an ID
    */
    @GetMapping("/{id}")
    public Activity getById (@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    /*
    Deletes activities with an ID
    */

    @DeleteMapping("/{id}")
    @Transactional
    public void deleteActivity(@PathVariable Long id) {
        Activity activity = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Long informationId = activity.getInformation().getInformationId();
        Long FacilityId = activity.getFacilityId();
        if(FacilityId != null){
        facilityRepository.deleteById(FacilityId);}
        participantsRepo.deleteAllByActivity_ActivityId(id);
        informationTagRepository.deleteByInformationInformationId(informationId);
        infoPicRepository.deleteById(informationId); // hvis informationId er InfoPic-tabellens id
        repo.delete(activity);
        informationRepo.deleteById(informationId);
    }


    @GetMapping("/groups/{groupId}")
    public List<Activity> getGroupsByActivity(@PathVariable Long groupId) {
        return repo.findByGroupId(groupId);
    }
}