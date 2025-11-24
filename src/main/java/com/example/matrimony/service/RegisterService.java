package com.example.matrimony.service;

import com.example.matrimony.dto.RegisterDTO;
import com.example.matrimony.exception.DuplicateResourceException;
import com.example.matrimony.exception.ResourceNotFoundException;
import com.example.matrimony.model.Register;
import com.example.matrimony.repository.RegisterRepository;

import org.springframework.stereotype.Service;

@Service
public class RegisterService {

    private final RegisterRepository accountRepo;

    public RegisterService(RegisterRepository accountRepo) {
        this.accountRepo = accountRepo;
    }

    public void registerAccount(RegisterDTO dto) {
        
        if (accountRepo.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email already exists: " + dto.getEmail());
        }
        if (accountRepo.existsByMobileNumber(dto.getMobileNumber())) {
            throw new DuplicateResourceException("Mobile number already exists: " + dto.getMobileNumber());
        }

        Register account = new Register();
        account.setMobileNumber(dto.getMobileNumber());
        account.setEmail(dto.getEmail());
        account.setPassword(dto.getPassword());
        accountRepo.save(account);
    }

    public Register getAccount(Long accountId) {
        return accountRepo.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with ID: " + accountId));
    }

    public void deleteAccount(Long accountId) {
        if (!accountRepo.existsById(accountId)) {
            throw new ResourceNotFoundException("Account not found with ID: " + accountId);
        }
        accountRepo.deleteById(accountId);
    }
}