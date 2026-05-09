package com.rodex.rodex.features.auth.data;

import com.rodex.rodex.features.auth.domain.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserEntity toEntity(User domain) {
        if (domain == null) return null;

        UserEntity entity = new UserEntity();

        entity.setId(domain.getId());
        entity.setFirstName(domain.getFirstName());
        entity.setLastName(domain.getLastName());
        entity.setEmail(domain.getEmail());
        entity.setPassword(domain.getPassword());

        entity.setFirebaseUid(domain.getFirebaseUid());
        entity.setProfilePicture(domain.getProfilePicture());
        entity.setPhoneNumber(domain.getPhoneNumber());
        entity.setEnabled(domain.isEnabled());
        entity.setRole(domain.getRole());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());

        return entity;
    }

    public User toDomain(UserEntity entity) {
        if (entity == null) return null;

        User domain = new User();

        domain.setId(entity.getId());
        domain.setFirstName(entity.getFirstName());
        domain.setLastName(entity.getLastName());
        domain.setEmail(entity.getEmail());
        domain.setPassword(entity.getPassword());

    domain.setProfilePicture(entity.getProfilePicture());
            domain.setFirebaseUid(entity.getFirebaseUid());

        domain.setPhoneNumber(entity.getPhoneNumber());
        domain.setEnabled(entity.isEnabled());
        domain.setRole(entity.getRole());
        domain.setCreatedAt(entity.getCreatedAt());
        domain.setUpdatedAt(entity.getUpdatedAt());

        return domain;
    }
}