package com.examly.springapp.repository;

import com.examly.springapp.model.UserRoleMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRoleMappingRepo extends JpaRepository<UserRoleMapping, Long> {

    @Query("SELECT u FROM UserRoleMapping u WHERE u.userId = :userId")
    List<UserRoleMapping> findByUserId(@Param("userId") Long userId);

    @Query("SELECT u FROM UserRoleMapping u WHERE u.userId = :userId AND u.roleId = :roleId")
    UserRoleMapping findByUserIdAndRoleId(@Param("userId") Long userId, @Param("roleId") Long roleId);
}
