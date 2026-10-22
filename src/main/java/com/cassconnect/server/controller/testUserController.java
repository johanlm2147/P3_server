package com.cassconnect.server.controller;

import com.cassconnect.server.entity.testUser;
import com.cassconnect.server.repository.testUserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/testUser")
@CrossOrigin(origins = "http://localhost:5173") // tillad din klient
public class testUserController {

    private final testUserRepository repo;

    public testUserController(testUserRepository repo) { this.repo = repo; }

    @GetMapping
    public List<testUser> getAll() { return repo.findAll(); }

    @PostMapping
    public testUser create(@RequestBody testUser testUser) { return repo.save(testUser); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
