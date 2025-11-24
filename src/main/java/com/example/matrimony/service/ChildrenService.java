package com.example.matrimony.service;

import com.example.matrimony.dto.ChildrenDetailsDTO;
import com.example.matrimony.exception.ResourceNotFoundException;
import com.example.matrimony.model.ChildrenDetails;
import com.example.matrimony.model.Profile;
import com.example.matrimony.repository.ChildrenDetailsRepository;
import com.example.matrimony.repository.ProfileRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChildrenService {

    private final ChildrenDetailsRepository childrenRepo;
    private final ProfileRepository profileRepo;

    public ChildrenService(ChildrenDetailsRepository childrenRepo, ProfileRepository profileRepo) {
        this.childrenRepo = childrenRepo;
        this.profileRepo = profileRepo;
    }

    public void addChildrenDetails(Long profileId, ChildrenDetailsDTO dto) {
        Profile profile = profileRepo.findById(profileId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found with ID: " + profileId));

        ChildrenDetails children = new ChildrenDetails();
        children.setProfile(profile);
        children.setChildrenCount(dto.getChildrenCount());

        childrenRepo.save(children);
    }

    
    public List<Profile> getProfilesWithChildrenByAccount(Long accountId) {
        return profileRepo.findByAccountId(accountId);
    }
}