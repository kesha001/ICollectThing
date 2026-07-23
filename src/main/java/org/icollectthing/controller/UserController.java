package org.icollectthing.controller;

import org.icollectthing.model.dto.UserDetailsDto;
import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.User;
import org.icollectthing.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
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

    public UserController(UserService userService, ItemService itemService) {
        this.userService = userService;
        this.itemService = itemService;
    }

    @GetMapping("/")
    public String getUsers(){
        return "List of all the users";
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id){
        return userService.findUserById(id);
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<UserDetailsDto> getUserDetailsById(@PathVariable Long id){
        User u = userService.findUserById(id);
        if (u == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        List<Item> userItems = itemService.findItemsByUserId(u.getId());
        return new ResponseEntity<UserDetailsDto>(new UserDetailsDto(u, userItems), HttpStatus.OK);
    }

    @PostMapping("/")
    @ResponseStatus(HttpStatus.CREATED)
    public String addUser(){
        return "Used should be added here";
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public String updateUser(@PathVariable Long id) {
        return String.format("User with id %s updated!", id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser() {
        return;
    }

    @GetMapping("/connect")
    public void connect(){
//        userService.connect();
    }

}
