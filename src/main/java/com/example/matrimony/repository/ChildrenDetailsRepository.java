package com.example.matrimony.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.matrimony.model.ChildrenDetails;

import java.util.List;

public interface ChildrenDetailsRepository extends JpaRepository<ChildrenDetails, Long> {
    List<ChildrenDetails> findByProfileId(Long profileId);
}