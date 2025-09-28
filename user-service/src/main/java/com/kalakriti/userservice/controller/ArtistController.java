package com.kalakriti.userservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kalakriti.sharedlibrary.dto.ArtistProfileDto;
import com.kalakriti.userservice.entity.ArtistProfile;
import com.kalakriti.userservice.service.ArtistProfileService;

@RestController
@RequestMapping("/api/artists/profile")
@Validated
public class ArtistController {

    private final ArtistProfileService profileService;

    public ArtistController(ArtistProfileService profileService) {
        this.profileService = profileService;
    }

    @PostMapping
    public ResponseEntity<ArtistProfileDto> createProfile(@RequestBody @Validated ArtistProfile profile) {
        return ResponseEntity.ok(profileService.createProfile(profile));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArtistProfileDto> updateProfile(@PathVariable Long id, @RequestBody @Validated ArtistProfile profile) {
        profile.setId(id);
        return ResponseEntity.ok(profileService.updateProfile(id, profile));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ArtistProfileDto> getProfileByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(profileService.getByUserId(userId));
    }
}
