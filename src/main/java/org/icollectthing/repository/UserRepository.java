package org.icollectthing.repository;

import org.icollectthing.model.entity.User;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {

    public Optional<User> findUserByEmail(String email);

    public Optional<User> findUserByUsername(String username);

    @Modifying
    @Query("INSERT INTO USERS_ROLES (USER_ID, ROLE_ID) " +
            "VALUES (:userId, :roleId)")
    public boolean insertUserRole(@Param("userId") Long userId,
                                  @Param("roleId") Long roleId);

    @Query("SELECT ROLE_ID " +
            "FROM USERS_ROLES " +
            "WHERE USER_ID = :userId")
    public List<Long> findUsersRoleIdsByUserId(@Param("userId") Long userId);
}
