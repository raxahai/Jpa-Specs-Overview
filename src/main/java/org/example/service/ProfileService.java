package org.example.service;

import org.example.entity.Profile;
import org.example.repository.ProfileRepository;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {
    public final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public Profile save(Profile p) {
        return profileRepository.save(p);
    }
}
