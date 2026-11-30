package com.cassconnect.server.controller;

import com.cassconnect.server.entity.InformationTag.InformationTag;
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

    //GET   /api/informationtag/information/{informationId}/tag/{tagId}  Retrieves one information tag
    @GetMapping("/information/{informationId}/tag/{tagId}")
    public InformationTag getInformationTag(@PathVariable Long informationId, @PathVariable Long tagId) {
        return repo.findByInformationInformationIdAndTagTagId(informationId, tagId)
                .orElseThrow(() -> new RuntimeException("Information tag not found"));
    }

    //GET   /api/informationtag/information/{informationId}  Retrieves all tags for an information entry
    @GetMapping("/information/{informationId}")
    public List<InformationTag> getTagsByInformation(@PathVariable Long informationId) {
        return repo.findByInformationInformationId(informationId);
    }

    //DELETE /api/informationtag/information/{informationId}/tag/{tagId}  Removes a tag from an information entry
    @DeleteMapping("/information/{informationId}/tag/{tagId}")
    public void deleteInformationTag(@PathVariable Long informationId, @PathVariable Long tagId) {
        InformationTag informationTag = repo.findByInformationInformationIdAndTagTagId(informationId, tagId)
                .orElseThrow(() -> new RuntimeException("Information tag not found"));
        repo.delete(informationTag);
    }

}