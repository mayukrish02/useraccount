package com.examly.springapp.controller;

import com.examly.springapp.model.Profile;
import com.examly.springapp.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @PostMapping
    public ResponseEntity<Profile> addProfile(@RequestBody Profile profile) {
        return new ResponseEntity<>(profileService.createProfile(profile), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Profile>> getAllProfiles() {
        return ResponseEntity.ok(profileService.getAllProfiles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profile> getProfileById(@PathVariable Long id) {
        Profile profile = profileService.getProfileById(id);
        return profile != null
                ? ResponseEntity.ok(profile)
                : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profile> updateProfile(
            @PathVariable Long id,
            @RequestBody Profile profile) {
        Profile updated = profileService.updateProfile(id, profile);
        return updated != null
                ? ResponseEntity.ok(updated)
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<Profile>> getProfileByName(@PathVariable String name) {
        Profile profile = profileService.getProfileByName(name);
        if (profile != null) {
            return ResponseEntity.ok(List.of(profile));
        }
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/search/{name}/{address}")
    public ResponseEntity<List<Profile>> getProfilesByNameAndAddress(
            @PathVariable String name,
            @PathVariable String address) {
        List<Profile> profiles = profileService.getProfilesByNameAndAddress(name, address);
        return ResponseEntity.ok(profiles);
    }
}
