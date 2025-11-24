package com.example.matrimony.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.matrimony.model.Register;

public interface RegisterRepository extends JpaRepository<Register, Long> {

    // Check if email already exists
    boolean existsByEmail(String email);

    // Check if mobile number already exists
    boolean existsByMobileNumber(String mobileNumber);

    // Find account by email
    Register findByEmail(String email);

    // Find account by mobile number
    Register findByMobileNumber(String mobileNumber);
}
