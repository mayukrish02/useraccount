package com.examly.springapp.service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepo profileRepo;

    @Override
    public Profile createProfile(Profile profile) {
        return profileRepo.save(profile);
    }

    @Override
    public List<Profile> getAllProfiles() {
        return profileRepo.findAll();
    }

    @Override
    public Profile getProfileById(Long id) {
        return profileRepo.findById(id).orElse(null);
    }

    @Override
    public Profile updateProfile(Long id, Profile profile) {
        Profile existing = profileRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(profile.getName());
            existing.setFirstName(profile.getFirstName());
            existing.setLastName(profile.getLastName());
            existing.setAddress(profile.getAddress());
            existing.setDob(profile.getDob());
            existing.setGender(profile.getGender());
            return profileRepo.save(existing);
        }
        return null;
    }

    @Override
    public Profile getProfileByName(String name) {
        return profileRepo.findByName(name);
    }

    @Override
    public List<Profile> getProfilesByNameAndAddress(String name, String address) {
        return profileRepo.findByNameAndAddress(name, address);
    }
}
