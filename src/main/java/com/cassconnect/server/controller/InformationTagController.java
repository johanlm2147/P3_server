package com.cassconnect.server.controller;

import com.cassconnect.server.entity.InformationTag;
import com.cassconnect.server.repository.InformationTagRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/informationtag")
@CrossOrigin(origins = "http://localhost:5173")
public class InformationTagController {

    private final InformationTagRepository repo;

    public InformationTagController(InformationTagRepository repo) {
        this.repo = repo;
    }

    //POST  /api/informationtag   Adds a tag to an information entry
    @PostMapping
    public InformationTag createInformationTag(@RequestBody InformationTag informationTag) {
        return repo.save(informationTag);
    }

    //GET   /api/informationtag/{id}  Retrieves information tag by ID
    @GetMapping("/{id}")
    public InformationTag getInformationTagById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Information tag not found"));
    }

    //GET   /api/informationtag/information/{informationId}  Retrieves all tags for an information entry
    @GetMapping("/information/{informationId}")
    public List<InformationTag> getTagsByInformation(@PathVariable Long informationId) {
        return repo.findByInformationInformationId(informationId);
    }

    //DELETE /api/informationtag/{id}  Removes a tag from an information entry
    @DeleteMapping("/{id}")
    public void deleteInformationTag(@PathVariable Long id) {
        repo.deleteById(id);
    }

}