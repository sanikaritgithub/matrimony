package com.example.matrimony.controller;

import com.example.matrimony.model.Profile;
import com.example.matrimony.service.ChildrenService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/children")
@Tag(name = "Children Details API", description = "Operations related to Children Details")
public class ChildrenController {

    private final ChildrenService childrenService;

    public ChildrenController(ChildrenService childrenService) {
        this.childrenService = childrenService;
    }

    @Operation(summary = "Get profiles with number of children for an account")
    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<Profile>> getProfilesWithChildrenByAccount(@PathVariable Long accountId) {
        return ResponseEntity.ok(childrenService.getProfilesWithChildrenByAccount(accountId));
    }
}