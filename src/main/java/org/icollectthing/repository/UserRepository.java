package org.icollectthing.repository;

import org.icollectthing.model.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {

    public Optional<User> findUserByEmail(String email);

    public Optional<User> findUserByUsername(String username);
}
