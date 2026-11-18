package com.cassconnect.server.controller;

import com.cassconnect.server.entity.FacilityRating;
import com.cassconnect.server.repository.FacilityRatingRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facilityrating")
@CrossOrigin(origins = "http://localhost:5173")
public class FacilityRatingController {

    private final FacilityRatingRepository repo;

    public FacilityRatingController(FacilityRatingRepository repo) {
        this.repo = repo;
    }

    // Creates new facility rating
    @PostMapping
    public FacilityRating createFacilityRating(@RequestBody FacilityRating facilityRating) {
        return repo.save(facilityRating);
    }

    // gets facility rating by ID
    @GetMapping("/{id}")
    public FacilityRating getFacilityRatingById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility rating not found"));
    }

    // gets all ratings for a facility
    @GetMapping("/facility/{facilityId}")
    public List<FacilityRating> getRatingsByFacility(@PathVariable Long facilityId) {
        return repo.findByFacilityFacilityId(facilityId);
    }

    // Updates existing facility rating
    @PutMapping("/{id}")
    public FacilityRating updateFacilityRating(@PathVariable Long id, @RequestBody FacilityRating updatedFacilityRating) {
        FacilityRating facilityRating = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility rating not found"));

        facilityRating.setRating(updatedFacilityRating.getRating());

        return repo.save(facilityRating);
    }

}