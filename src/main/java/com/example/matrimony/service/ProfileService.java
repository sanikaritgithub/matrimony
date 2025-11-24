package com.example.matrimony.service;

import com.example.matrimony.dto.ProfileDTO;
import com.example.matrimony.exception.ResourceNotFoundException;
import com.example.matrimony.model.Register;
import com.example.matrimony.model.Profile;
import com.example.matrimony.repository.RegisterRepository;
import com.example.matrimony.repository.ProfileRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileService {

    private final ProfileRepository profileRepo;
    private final RegisterRepository accountRepo;

    public ProfileService(ProfileRepository profileRepo, RegisterRepository accountRepo) {
        this.profileRepo = profileRepo;
        this.accountRepo = accountRepo;
    }

    // ✅ Create a new profile
    public void createProfile(Long accountId, ProfileDTO dto) {
        Register account = accountRepo.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with ID: " + accountId));

        Profile profile = new Profile();
        profile.setAccount(account);
        mapDtoToProfile(dto, profile);

        profileRepo.save(profile);
    }

    // ✅ Update an existing profile
    public void updateProfile(Long profileId, ProfileDTO dto) {
        Profile profile = profileRepo.findById(profileId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found with ID: " + profileId));

        mapDtoToProfile(dto, profile);
        profileRepo.save(profile);
    }

    // ✅ Get profile by ID
    public Profile getProfile(Long profileId) {
        return profileRepo.findById(profileId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found with ID: " + profileId));
    }

    // ✅ Delete profile by ID
    public void deleteProfile(Long profileId) {
        if (!profileRepo.existsById(profileId)) {
            throw new ResourceNotFoundException("Profile not found with ID: " + profileId);
        }
        profileRepo.deleteById(profileId);
    }

    // ✅ Search profiles by religion
    public List<Profile> searchProfilesByReligion(String religion) {
        return profileRepo.findByReligion(religion);
    }

    // ✅ Search profiles by caste
    public List<Profile> searchProfilesByCaste(String caste) {
        return profileRepo.findByCaste(caste);
    }

    // ✅ Search profiles by user type
    public List<Profile> searchProfilesByUserType(String userType) {
        return profileRepo.findByUserType(userType);
    }

    // ✅ Search profiles by marital status
    public List<Profile> searchProfilesByMaritalStatus(String maritalStatus) {
        return profileRepo.findByMaritalStatus(maritalStatus);
    }

    // ✅ Search profiles by number of children
    public List<Profile> searchProfilesByNumberOfChildren(Integer numberOfChildren) {
        return profileRepo.findByNumberOfChildren(numberOfChildren);
    }

    // ✅ Get all profiles for an account
    public List<Profile> getProfilesByAccount(Long accountId) {
        return profileRepo.findByAccountId(accountId);
    }

    // ✅ Helper method to map DTO to Profile entity
    private void mapDtoToProfile(ProfileDTO dto, Profile profile) {
        profile.setProfileFor(dto.getProfileFor());
        profile.setUserType(dto.getUserType());
        profile.setName(dto.getName());
        profile.setGender(dto.getGender());
        profile.setDob(dto.getDob());
        profile.setHeight(dto.getHeight());
        profile.setMotherTongue(dto.getMotherTongue());
        profile.setReligion(dto.getReligion());
        profile.setCaste(dto.getCaste());
        profile.setEducation(dto.getEducation());
        profile.setEmploymentDetails(dto.getEmploymentDetails());
        profile.setAddress(dto.getAddress());
        profile.setMaritalStatus(dto.getMaritalStatus());
        profile.setNumberOfChildren(dto.getNumberOfChildren());
    }
}