package com.examly.springapp.service;

import com.examly.springapp.model.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RoleService {

    Role createRole(Role role);

    Page<Role> getAllRoles(Pageable pageable);

    List<Role> getAllRoles();

    Role getRoleById(Long id);

    Role updateRole(Long id, Role role);

    void deleteRole(Long id);
}
