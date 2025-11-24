package com.example.matrimony.controller;


import com.example.matrimony.dto.RegisterDTO;
import com.example.matrimony.service.RegisterService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/register")
@Tag(name = "Register API", description = "Operations related to Account")
public class RegisterController {

    private final RegisterService accountService;

    public RegisterController(RegisterService accountService) {
        this.accountService = accountService;
    }

    @Operation(summary = "Register a new account")
    @PostMapping("/register")
    public ResponseEntity<String> registerAccount(@Valid @RequestBody RegisterDTO accountDTO) {
        accountService.registerAccount(accountDTO);
        return ResponseEntity.ok("Account registered successfully");
    }

    @Operation(summary = "Fetch account by ID")
    @GetMapping("/{accountId}")
    public ResponseEntity<Object> getAccount(@PathVariable Long accountId) {
        return ResponseEntity.ok(accountService.getAccount(accountId));
    }

    @Operation(summary = "Delete account by ID")
    @DeleteMapping("/{accountId}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long accountId) {
        accountService.deleteAccount(accountId);
        return ResponseEntity.ok("Account deleted successfully");
    }
}
