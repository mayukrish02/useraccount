package com.examly.springapp.service;

import com.examly.springapp.model.UserAccount;
import java.util.List;
import java.util.Optional;

public interface UserAccountService {
    UserAccount addUser(UserAccount user);
    UserAccount createUser(UserAccount user);
    List<UserAccount> getAllUsers();
    Optional<UserAccount> getUserById(Long id);
    UserAccount updateUser(Long id, UserAccount user);
}
