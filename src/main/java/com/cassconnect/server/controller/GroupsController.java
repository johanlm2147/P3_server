package com.cassconnect.server.controller;

import com.cassconnect.server.entity.Activity;
import com.cassconnect.server.entity.Groups;
import com.cassconnect.server.entity.InformationTag.InformationTag;
import com.cassconnect.server.repository.GroupsRepository;
import com.cassconnect.server.repository.MemberRelationRepository;
import jakarta.persistence.Id;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import com.cassconnect.server.repository.InformationRepository;
import com.cassconnect.server.repository.InformationTagRepository;
import com.cassconnect.server.repository.InfoPicRepository;
import com.cassconnect.server.repository.ActivityRepository;

import javax.swing.*;
import java.util.List;

@RestController
@RequestMapping("/api/groups")
@CrossOrigin(origins = "http://localhost:5173")
public class GroupsController {

    private final GroupsRepository repo;
    private final MemberRelationRepository memberRelationRepository;
    private final InformationRepository informationRepository;
    private final InfoPicRepository infoPicRepository;
    private final InformationTagRepository informationTagRepository;
    private final ActivityRepository activityRepository;

    public GroupsController(GroupsRepository repo, MemberRelationRepository memberRelationRepository, InformationRepository informationRepository, InfoPicRepository infoPicRepository, InformationTagRepository informationTagRepository, ActivityRepository activityRepository) {
        this.repo = repo;
        this.memberRelationRepository = memberRelationRepository;
        this.informationRepository = informationRepository;
        this.infoPicRepository = infoPicRepository;
        this.informationTagRepository = informationTagRepository;
        this.activityRepository = activityRepository;
    }

    // Creates new group
    @PostMapping
    public Groups createGroup(@RequestBody Groups group) {
        return repo.save(group);
    }

    // Gets Group by ID
    @GetMapping("/{id}")
    public Groups getGroupById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Group not found"));
    }

    // Gets all groups for an information entry
    @GetMapping("/information/{informationId}")
    public List<Groups> getGroupsByInformation(@PathVariable Long informationId) {
        return repo.findByInformationInformationId(informationId);
    }

    // Updates existing group
    @PutMapping("/{id}")
    public Groups updateGroup(@PathVariable Long id, @RequestBody Groups updatedGroup) {
        Groups group = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        group.setVerification(updatedGroup.isVerification());

        return repo.save(group);
    }

    @GetMapping
    public List<Groups> getAllGroups() {
        return repo.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<Groups> getGroupsByUser(@PathVariable Long userId) {
        return repo.findGroupsByUserId(userId);
    }


    @DeleteMapping("/{id}")
    @Transactional
    public void deletegroup(@PathVariable Long id) {
        if (activityRepository.existsByGroupId(id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Group can not be deleted when it has an activity"
            );
        }

        Groups groups = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Long informationId = groups.getInformation().getInformationId();

        memberRelationRepository.deleteAllByGroup_GroupId(id);
        informationTagRepository.deleteByInformationInformationId(informationId);
        infoPicRepository.deleteById(informationId); // hvis informationId er InfoPic-tabellens id
        repo.delete(groups);
        informationRepository.deleteById(informationId);
    }
}