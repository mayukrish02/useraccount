package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import java.util.List;

public interface UserRoleMappingService {

    UserRoleMapping create(UserRoleMapping mapping);

    List<UserRoleMapping> getAll();

    UserRoleMapping getById(Long id);

    UserRoleMapping update(Long id, UserRoleMapping mapping);

    List<UserRoleMapping> getByUserId(Long userId);

    UserRoleMapping getByUserIdAndRoleId(Long userId, Long roleId);
}
