package com.cassconnect.server.controller;

import com.cassconnect.server.entity.Activity;
import com.cassconnect.server.repository.ActivityRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins = "http://localhost:5173")
public class ActivityController {

    private final ActivityRepository repo;

    public ActivityController(ActivityRepository repo) {
        this.repo = repo;
    }

    /*
    Creates activities
     */
    @PostMapping
    public Activity createActivity(@RequestBody Activity activity) {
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


}