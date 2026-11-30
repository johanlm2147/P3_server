package com.cassconnect.server.controller;

import com.cassconnect.server.entity.FacilityTag.FacilityTag;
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

    //GET Gets one facility tag by facility and tag
    @GetMapping("/facility/{facilityId}/tag/{tagId}")
    public FacilityTag getFacilityTag(@PathVariable Long facilityId, @PathVariable Long tagId) {
        return repo.findByFacilityFacilityIdAndTagTagId(facilityId, tagId)
                .orElseThrow(() -> new RuntimeException("Facility tag not found"));
    }

    //GET Gets all tags for a facility
    @GetMapping("/facility/{facilityId}")
    public List<FacilityTag> getTagsByFacility(@PathVariable Long facilityId) {
        return repo.findByFacilityFacilityId(facilityId);
    }

    //Removes a tag from a facility
    @DeleteMapping("/facility/{facilityId}/tag/{tagId}")
    public void deleteFacilityTag(@PathVariable Long facilityId, @PathVariable Long tagId) {
        FacilityTag facilityTag = repo.findByFacilityFacilityIdAndTagTagId(facilityId, tagId)
                .orElseThrow(() -> new RuntimeException("Facility tag not found"));
        repo.delete(facilityTag);
    }

}