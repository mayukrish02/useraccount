package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {

    @Autowired
    private UserRoleMappingRepo repo;

    @Override
    public UserRoleMapping create(UserRoleMapping mapping) {
        return repo.save(mapping);
    }

    @Override
    public List<UserRoleMapping> getAll() {
        return repo.findAll();
    }

    @Override
    public UserRoleMapping getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public UserRoleMapping update(Long id, UserRoleMapping mapping) {
        UserRoleMapping existing = repo.findById(id).orElse(null);
        if (existing != null) {
            if (mapping.getUser() != null) {
                existing.setUser(mapping.getUser());
            }
            if (mapping.getRole() != null) {
                existing.setRole(mapping.getRole());
            }
            if (mapping.getUserId() != null) {
                existing.setUserId(mapping.getUserId());
            }
            if (mapping.getRoleId() != null) {
                existing.setRoleId(mapping.getRoleId());
            }
            return repo.save(existing);
        }
        return null;
    }

    @Override
    public List<UserRoleMapping> getByUserId(Long userId) {
        return repo.findByUserId(userId);
    }

    @Override
    public UserRoleMapping getByUserIdAndRoleId(Long userId, Long roleId) {
        return repo.findByUserIdAndRoleId(userId, roleId);
    }
}
