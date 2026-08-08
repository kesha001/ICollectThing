package org.icollectthing.service;

import org.icollectthing.model.entity.User;
import org.icollectthing.repository.UserRepository;
import org.icollectthing.security.CustomUserDetails;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService{

    @Autowired
    private UserRepository userRepository;

//    @Autowired
//    private CollectionRepository collectionRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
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
        // that oser owns instead of deleting them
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

    public User createUser(User newUser) {

        User existingUser = this.findUserByEmail(newUser.getEmail());

        if (existingUser == null) {
            return userRepository.save(newUser);
        }
//        duplicate detected
        return null;
    }

    public Optional<User> updateUser(Long userId, User updatedUser) {
        User existingUser = userRepository.findById(updatedUser.getId()).orElse(null);

        if (existingUser == null) {
            return Optional.empty();
        }

        // TODO: may be more fields after adding or make constructor to update fields
        existingUser.setUsername(updatedUser.getUsername());
        return Optional.of(userRepository.save(existingUser));
    }

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        User user = userRepository.findUserByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        CustomUserDetails userDetails = new CustomUserDetails(user);
        return userDetails;
    }
}
