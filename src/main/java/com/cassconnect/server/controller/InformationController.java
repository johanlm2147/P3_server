package com.cassconnect.server.controller;

import com.cassconnect.server.entity.Information;
import com.cassconnect.server.repository.InformationRepository;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/information")
@CrossOrigin(origins = "http://localhost:5173")
public class InformationController {

    private final InformationRepository repo;

    public InformationController(InformationRepository repo) {
        this.repo = repo;
    }



    //POST	/api/information	Creates new information
    @PostMapping
    public Information createInformation(@RequestBody Information information) {
        return repo.save(information);
    }


    //GET	/api/information/{id}	Retrieves information by ID
    @GetMapping("/{id}")
    public Information getInformationById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Information not found"));
    }


    //PUT	/api/information/{id}	Updates existing information
    @PutMapping("/{id}")
    public Information updateInformation(@PathVariable Long id, @RequestBody Information updatedInformation) {
        Information information = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Information not found"));

        information.setName(updatedInformation.getName());
        information.setDescription(updatedInformation.getDescription());
        information.setCreationDate(updatedInformation.getCreationDate());
        information.setPublic(updatedInformation.isPublic());

        return repo.save(information);
    }

}
