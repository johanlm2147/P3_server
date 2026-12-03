package com.cassconnect.server.controller;

import com.cassconnect.server.entity.Activity;
import com.cassconnect.server.entity.Groups;
import com.cassconnect.server.entity.Information;
import com.cassconnect.server.repository.ActivityRepository;
import com.cassconnect.server.repository.InformationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins = "http://localhost:5173")
public class ActivityController {

    private final ActivityRepository repo;
    private final InformationRepository informationRepo;


    public ActivityController(ActivityRepository repo, InformationRepository informationRepo) {
        this.repo = repo;
        this.informationRepo = informationRepo;
    }

    /*
    Creates activities
     */
    @PostMapping
    public Activity createActivity(@RequestBody Activity activity) {

        if (activity.getInformation() == null ||
                activity.getInformation().getInformationId() == null) {
            throw new RuntimeException("Information ID is required");

        }
        Long informationId = activity.getInformation().getInformationId();

        Information information = informationRepo.findById(informationId)
                .orElseThrow(() -> new RuntimeException("Information not found"));

        activity.setInformation(information);


        return repo.save(activity);
    }

    /*
    Shows all activities
    */
    @GetMapping
    public List<Activity> getAllActivities() {
        return repo.findAll();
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
    @DeleteMapping ("/{id}")
    public void deleteActivity(@PathVariable Long id) {
        repo.deleteById(id);
    }

    @GetMapping("/groups/{groupId}")
    public List<Activity> getGroupsByActivity(@PathVariable Long groupId) {
        return repo.findByGroupId(groupId);
    }
}