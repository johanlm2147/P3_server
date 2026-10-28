package com.cassconnect.server.controller;

import com.cassconnect.server.entity.User;
import com.cassconnect.server.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserRepository repo;

    public UserController(UserRepository repo) { this.repo = repo; }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (repo.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.status(409).body(Map.of("error", "Email er allerede i brug"));
        }

        user.setSignupDate(LocalDate.now());
        user.setBanished(false);
        user.setAdminRights(false);
        return ResponseEntity.ok(repo.save(user));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        Optional<User> found = repo.findByEmail(body.get("email"));

        if (found.isPresent() && found.get().getPassword().equals(body.get("password"))) {
            return ResponseEntity.ok(found.get());
        } else {
            return ResponseEntity.status(401).body(Map.of("error", "Forkert email eller password"));
        }
    }

    @GetMapping
    public List<User> getAll() { return repo.findAll(); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}