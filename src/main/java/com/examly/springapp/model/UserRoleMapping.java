package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class UserRoleMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "role_id")
    private Long roleId;

    @Transient
    private UserAccount user;

    @Transient
    private Role role;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getRoleId() { return roleId; }
    public void setRoleId(Long roleId) { this.roleId = roleId; }

    public UserAccount getUser() { 
        if (user == null && userId != null) {
            user = new UserAccount();
            user.setId(userId);
        }
        return user; 
    }
    public void setUser(UserAccount user) { 
        this.user = user;
        if (user != null) {
            this.userId = user.getId();
        }
    }

    public Role getRole() { 
        if (role == null && roleId != null) {
            role = new Role();
            role.setId(roleId);
        }
        return role; 
    }
    public void setRole(Role role) { 
        this.role = role;
        if (role != null) {
            this.roleId = role.getId();
        }
    }
}
