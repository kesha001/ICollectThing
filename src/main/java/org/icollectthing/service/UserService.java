package org.icollectthing.service;

import org.icollectthing.model.dto.UserDto;
import org.icollectthing.model.dto.UserRegisterDto;
import org.icollectthing.model.entity.User;
import org.icollectthing.repository.UserRepository;
import org.icollectthing.security.Role;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    @Autowired
    private UserRepository userRepository;

    @Autowired
    // careful with circular imports, need to keep that UserService imports role and not otherwise
    private RoleService roleService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUserInstance(UserRegisterDto user) {
        User newUser = new User(
                user.getUsername(),
                user.getEmail(),
                passwordEncoder.encode(user.getPasswordRaw()),
                true,
                true,
                true,
                true
        );

        return newUser;
    }

    public List<User> findAllUsers() {
        List<User> res = new ArrayList<>();
        userRepository.findAll().forEach(res::add);

        return res;
    }

    public boolean deleteUserById(Long userId) {
        User existingUser = userRepository.findById(userId).orElse(null);
        if (existingUser == null) {
            return false;
        }

        // This type of solution if we want to leave objects
        // that user owns instead of deleting them
//        collectionRepository.findByOwner(existingUser.getId())
//                .forEach((c) -> {
//                    c.setOwner(null);
//                    collectionRepository.save(c);
//                });

        userRepository.deleteById(userId);
        return true;
    }

    public User findUserById(Long userId) {
        return userRepository.findById(userId).orElse(null);
    }

    public User findUserByEmail(String email) {
        return userRepository.findUserByEmail(email).orElse(null);
    }

    public Optional<User> findUserByUsername(String username) {
        return userRepository.findUserByUsername(username);
    }


    public User createUser(User user) {


        User existingUser = this.findUserByEmail(user.getEmail());

        if (existingUser == null) {
            // here not sure if it's okay to add both user and roles separately
            // what happens if user gets added but roles fail to added?

            // role ids to add to the new saved user
            // we need to persist roles in the db
            List<String> userRoles = List.copyOf(user.getRoleNames());

            List<Long> roleIds = roleService.findAllByName(userRoles);

            User savedUser = userRepository.save(user);

            roleIds.forEach(
                    roleId ->
                            this.createUserRoleConnection(savedUser.getId(), roleId)
            );

            return savedUser;
        }

        log.trace("Could not create user");
        return null;
    }




    public Optional<User> updateUser(Long userId, UserDto updatedUser) {
        log.debug("TRY TO SEARCH FOR USER WITH ID {}", userId);
        User existingUser = userRepository.findById(userId).orElse(null);
        log.debug("FOUND EXISTING USER FROM REPO {}", existingUser);
        if (existingUser == null) {
            return Optional.empty();
        }

        // TODO: may be more fields after adding or make constructor to update fields
        existingUser.setUsername(updatedUser.username());
        return Optional.of(userRepository.save(existingUser));
    }

    public boolean createUserRoleConnection(Long userId, Long roleId) {

        // double check in case something went wrong before
        if (this.existsById(userId) && roleService.existsById(roleId)){
            return userRepository.insertUserRole(userId, roleId);
        }

        log.trace("Could not create user role connection");
        return false;
    }

    public List<Long> findUsersRoleIdsByUserId(Long userId){
        return userRepository.findUsersRoleIdsByUserId(userId);
    }

    public boolean existsById(Long userId) {
        return userRepository.existsById(userId);
    }

}
