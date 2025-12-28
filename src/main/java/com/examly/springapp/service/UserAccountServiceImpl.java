package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;
import com.examly.springapp.service.UserAccountService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    private final UserAccountRepo userAccountRepo;

    public UserAccountServiceImpl(UserAccountRepo userAccountRepo) {
        this.userAccountRepo = userAccountRepo;
    }

    @Override
    public UserAccount addUser(UserAccount user) {
        return userAccountRepo.save(user);
    }

    @Override
    public UserAccount createUser(UserAccount user) {
        return userAccountRepo.save(user);
    }

    @Override
    public List<UserAccount> getAllUsers() {
        return userAccountRepo.findAll();
    }

    @Override
    public Optional<UserAccount> getUserById(Long id) {
        return userAccountRepo.findById(id);
    }

    @Override
    public UserAccount updateUser(Long id, UserAccount user) {
        return userAccountRepo.findById(id).map(u -> {
            u.setUsername(user.getUsername());
            u.setEmail(user.getEmail());
            return userAccountRepo.save(u);
        }).orElseThrow(() -> new RuntimeException("User not found"));
    }
}
