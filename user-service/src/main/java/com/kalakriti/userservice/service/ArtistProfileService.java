package com.kalakriti.userservice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kalakriti.sharedlibrary.dto.ArtistProfileDto;
import com.kalakriti.sharedlibrary.exception.ResourceNotFoundException;
import com.kalakriti.userservice.entity.ArtistProfile;
import com.kalakriti.userservice.mapper.UserMapper;
import com.kalakriti.userservice.repository.ArtistProfileRepository;

@Service
@Transactional(readOnly = true)
public class ArtistProfileService {

    private final ArtistProfileRepository repository;

    public ArtistProfileService(ArtistProfileRepository repository) {
        this.repository = repository;
    }

    public ArtistProfileDto getByUserId(Long userId) {
        return repository.findByUserId(userId)
                .map(UserMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Artist profile not found for user: " + userId));
    }

    @Transactional
    public ArtistProfileDto createProfile(ArtistProfile profile) {
        ArtistProfile saved = repository.save(profile);
        return UserMapper.toDto(saved);
    }

    @Transactional
    public ArtistProfileDto updateProfile(Long id, ArtistProfile updates) {
        ArtistProfile profile = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artist profile not found with id: " + id));

        profile.setBio(updates.getBio());
        profile.setContactInformation(updates.getContactInformation());
        profile.setProfileImageUrl(updates.getProfileImageUrl());
        profile.setSocialMediaLinks(updates.getSocialMediaLinks());

        ArtistProfile saved = repository.save(profile);
        return UserMapper.toDto(saved);
    }
}
