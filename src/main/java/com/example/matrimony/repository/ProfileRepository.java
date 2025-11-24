package com.example.matrimony.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.matrimony.model.Profile;

import java.util.List;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

    List<Profile> findByAccountId(Long accountId);
    List<Profile> findByReligion(String religion);
    List<Profile> findByCaste(String caste);
    List<Profile> findByUserType(String userType);

    List<Profile> findByMaritalStatus(String maritalStatus);
    List<Profile> findByNumberOfChildren(Integer numberOfChildren);
}