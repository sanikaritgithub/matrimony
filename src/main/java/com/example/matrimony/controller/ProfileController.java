package com.example.matrimony.controller;

import com.example.matrimony.dto.ProfileDTO;
import com.example.matrimony.model.Profile;
import com.example.matrimony.service.ProfileService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/profiles")
@Tag(name = "Profile API", description = "Operations related to Profiles")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @Operation(summary = "Create a new profile for an account")
    @PostMapping("/account/{accountId}")
    public ResponseEntity<String> createProfile(@PathVariable Long accountId,
                                                @Valid @RequestBody ProfileDTO dto) {
        profileService.createProfile(accountId, dto);
        return ResponseEntity.ok("Profile created successfully");
    }

    @Operation(summary = "Update an existing profile")
    @PutMapping("/{profileId}")
    public ResponseEntity<String> updateProfile(@PathVariable Long profileId,
                                                @Valid @RequestBody ProfileDTO dto) {
        profileService.updateProfile(profileId, dto);
        return ResponseEntity.ok("Profile updated successfully");
    }

    @Operation(summary = "Search profiles by religion")
    @GetMapping("/search/religion")
    public ResponseEntity<List<Profile>> searchByReligion(@RequestParam String religion) {
        return ResponseEntity.ok(profileService.searchProfilesByReligion(religion));
    }

    @Operation(summary = "Search profiles by caste")
    @GetMapping("/search/caste")
    public ResponseEntity<List<Profile>> searchByCaste(@RequestParam String caste) {
        return ResponseEntity.ok(profileService.searchProfilesByCaste(caste));
    }

    @Operation(summary = "Search profiles by marital status")
    @GetMapping("/search/maritalStatus")
    public ResponseEntity<List<Profile>> searchByMaritalStatus(@RequestParam String maritalStatus) {
        return ResponseEntity.ok(profileService.searchProfilesByMaritalStatus(maritalStatus));
    }

    @Operation(summary = "Get profile for an account")
    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<Profile>> getProfilesByAccount(@PathVariable Long accountId) {
        return ResponseEntity.ok(profileService.getProfilesByAccount(accountId));
    }
}