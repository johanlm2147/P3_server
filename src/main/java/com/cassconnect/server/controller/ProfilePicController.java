package com.cassconnect.server.controller;

import com.cassconnect.server.entity.ProfilePic;
import com.cassconnect.server.entity.User;
import com.cassconnect.server.repository.ProfilePicRepository;
import com.cassconnect.server.repository.UserRepository;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URLConnection;

@RestController
@RequestMapping("/api/profilepic")
@CrossOrigin(origins = "http://localhost:5173")
public class ProfilePicController {

    private final ProfilePicRepository repo;
    private final UserRepository userRepo;

    public ProfilePicController(ProfilePicRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    // Uploads a profile picture for a user
    @PostMapping("/{userId}")
    public ResponseEntity<Void> createProfilePic(@PathVariable Long userId,
                                                 @RequestParam("file") MultipartFile file) throws IOException {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ProfilePic profilePic = new ProfilePic();
        profilePic.setUser(user);
        profilePic.setProfilePic(file.getBytes());
        repo.save(profilePic);

        return ResponseEntity.ok().build();
    }

    // Gets the profile picture for a user
    @GetMapping("/{userId}")
    public ResponseEntity<byte[]> getProfilePic(@PathVariable Long userId) throws IOException {
        ProfilePic profilePic = repo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Profile picture not found"));

        byte[] bytes = profilePic.getProfilePic();

        //works out which kind of picture it is
        String contentType = URLConnection.guessContentTypeFromStream(new ByteArrayInputStream(bytes));
        MediaType mediaType = contentType != null
                ? MediaType.parseMediaType(contentType)
                : MediaType.APPLICATION_OCTET_STREAM;

        return ResponseEntity.ok().contentType(mediaType).body(bytes);
    }

    // Replaces the profile picture for a user
    @PutMapping("/{userId}")
    public ResponseEntity<Void> updateProfilePic(@PathVariable Long userId,
                                                 @RequestParam("file") MultipartFile file) throws IOException {
        ProfilePic profilePic = repo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Profile picture not found"));

        profilePic.setProfilePic(file.getBytes());
        repo.save(profilePic);

        return ResponseEntity.ok().build();
    }

    // Removes the profile picture for a user
    @DeleteMapping("/{userId}")
    public void deleteProfilePic(@PathVariable Long userId) {
        repo.deleteById(userId);
    }

}