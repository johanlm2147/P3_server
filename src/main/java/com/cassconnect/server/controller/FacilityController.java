package com.cassconnect.server.controller;

import com.cassconnect.server.entity.Facility;
import com.cassconnect.server.repository.FacilityRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/facility")
@CrossOrigin(origins = "http://localhost:5173")
public class FacilityController {

    private final FacilityRepository repo;

    public FacilityController(FacilityRepository repo) {
        this.repo = repo;
    }

    // Creates new facility
    @PostMapping
    public Facility createFacility(@RequestBody Facility facility) {
        return repo.save(facility);
    }

    @GetMapping
    public List<Facility> getAllFacilities() {
        return repo.findAll();
    }

    // Retrieves facility by ID
    @GetMapping("/{id}")
    public Facility getFacilityById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility not found"));
    }

    // Updates existing facility
    @PutMapping("/{id}")
    public Facility updateFacility(@PathVariable Long id, @RequestBody Facility updatedFacility) {
        Facility facility = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility not found"));

        facility.setName(updatedFacility.getName());
        facility.setLocation(updatedFacility.getLocation());
        facility.setCoordinates(updatedFacility.getCoordinates());
        facility.setDescription(updatedFacility.getDescription());

        return repo.save(facility);
    }

}