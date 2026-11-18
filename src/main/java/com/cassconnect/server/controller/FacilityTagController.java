package com.cassconnect.server.controller;

import com.cassconnect.server.entity.FacilityTag;
import com.cassconnect.server.repository.FacilityTagRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facilitytag")
@CrossOrigin(origins = "http://localhost:5173")
public class FacilityTagController {

    private final FacilityTagRepository repo;

    public FacilityTagController(FacilityTagRepository repo) {
        this.repo = repo;
    }

    // Adds a tag to a facility
    @PostMapping
    public FacilityTag createFacilityTag(@RequestBody FacilityTag facilityTag) {
        return repo.save(facilityTag);
    }

    //GET Gets facility tag by ID
    @GetMapping("/{id}")
    public FacilityTag getFacilityTagById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility tag not found"));
    }

    //GET Gets all tags for a facility
    @GetMapping("/facility/{facilityId}")
    public List<FacilityTag> getTagsByFacility(@PathVariable Long facilityId) {
        return repo.findByFacilityFacilityId(facilityId);
    }

    //Removes a tag from a facility
    @DeleteMapping("/{id}")
    public void deleteFacilityTag(@PathVariable Long id) {
        repo.deleteById(id);
    }

}