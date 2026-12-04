package com.cassconnect.server.controller;

import com.cassconnect.server.entity.User;
import com.cassconnect.server.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;



import java.time.LocalDate;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class
UserController {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (user.getEmail() == null
                || !user.getEmail().matches("(?i)^[^@\\s]+@([a-z0-9-]+\\.)*aau\\.dk$")) {
            return ResponseEntity.badRequest().body(Map.of("error", "AAU mail required"));
        }
        if (user.getPassword() == null || user.getPassword().length() < 8) {
            return ResponseEntity.badRequest().body(Map.of("error", "Password must be at least 8 characters"));
        }
        //skal laves i frontend også
        if (repo.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.status(409).body(Map.of("error", "Email is already in use"));
        }

        user.setUserId(null);                                  // force a new row
        user.setPassword(encoder.encode(user.getPassword()));  // hash the password
        user.setSignupDate(LocalDate.now());
        user.setBanished(false);
        user.setAdminRights(false);
        user.setAdminNote(null);
        return ResponseEntity.ok(repo.save(user));
    }

    public record UserSummary(Long userId, String username, String email) {}

    @GetMapping
    public List<UserSummary> getAllUsers() {
        return repo.findAll().stream()
                .map(u-> new UserSummary(u.getUserId(), u.getName(), u.getEmail()))
                .toList();
        
    }

}
