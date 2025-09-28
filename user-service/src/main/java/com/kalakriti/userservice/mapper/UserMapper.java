package com.kalakriti.userservice.mapper;

import com.kalakriti.sharedlibrary.dto.ArtistProfileDto;
import com.kalakriti.sharedlibrary.dto.UserDto;
import com.kalakriti.userservice.entity.ArtistProfile;
import com.kalakriti.userservice.entity.User;

public final class UserMapper {

    private UserMapper() {
    }

    public static UserDto toDto(User user) {
        if (user == null) {
            return null;
        }
        return new UserDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getUserType(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

    public static ArtistProfileDto toDto(ArtistProfile profile) {
        if (profile == null) {
            return null;
        }
        return new ArtistProfileDto(
                profile.getId(),
                profile.getBio(),
                profile.getProfileImageUrl(),
                profile.getContactInformation(),
                profile.getSocialMediaLinks(),
                profile.getUserId(),
                profile.getCreatedAt(),
                profile.getUpdatedAt()
        );
    }
}
