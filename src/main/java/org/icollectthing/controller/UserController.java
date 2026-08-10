package org.icollectthing.controller;

import org.icollectthing.model.dto.UsersCollectionsDto;
import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.User;
import org.icollectthing.security.CustomUserDetails;
import org.icollectthing.service.CollectionService;
import org.icollectthing.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PathVariable;


import org.springframework.http.HttpStatus;

import org.icollectthing.service.UserService;

import java.util.List;

@RestController
@RequestMapping("api/users")
public class UserController {

    @Autowired
    private final UserService userService;

    @Autowired
    private final ItemService itemService;

    @Autowired
    private final CollectionService collectionService;

    public UserController(UserService userService, ItemService itemService, CollectionService collectionService) {
        this.userService = userService;
        this.itemService = itemService;
        this.collectionService = collectionService;
    }

//    do i need it?
    @GetMapping("/")
    public ResponseEntity<List<User>> getUsers(){

        List<User> users = userService.findAllUsers();

        return new ResponseEntity<List<User>>(users, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id){
        User user = userService.findUserById(id);

        if (user == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<User>(user, HttpStatus.OK);
    }

    @PostMapping("/")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<User> createUser(@RequestBody User user){

        User createdUser = userService.createUser(user);
        // TODO: Add more validations

        if (createdUser == null) {
            // could not create user (e.g. duplicate)
            // TODO: add actual message in response mb with  HttpHeaders headers = new HttpHeaders();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        // user created
        return new ResponseEntity<User>(createdUser, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        User updatedUser = userService.updateUser(id, user).orElse(null);

        if (updatedUser == null){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<User>(updatedUser, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUserById(id);
    }

    @GetMapping("/{id}/collections")
    public ResponseEntity<UsersCollectionsDto> getUserDetailsById(@PathVariable Long id){
        User u = userService.findUserById(id);
        if (u == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        List<Collection> userCollections = collectionService.findCollectionsByUserId(u.getId());
        return new ResponseEntity<UsersCollectionsDto>(new UsersCollectionsDto(u, userCollections), HttpStatus.OK);
    }



    @GetMapping("/profile")
    public String getProfile(@AuthenticationPrincipal CustomUserDetails userDetails) {
        User user = userDetails.getUser(); // Access custom User object
        return "Profile:\n" +
                "Username: " + user.getUsername() + "\n" +
                "Email: " + user.getEmail() + "\n Authorities: " + userDetails.getAuthorities();
    }

}
