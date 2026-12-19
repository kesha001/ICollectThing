package org.icollectthing.controller;

import jakarta.validation.Valid;
import org.icollectthing.model.dto.UserDto;
import org.icollectthing.model.dto.UserRegisterDto;
import org.icollectthing.model.dto.UsersCollectionsDto;
import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.User;
import org.icollectthing.security.CustomUserDetails;
import org.icollectthing.service.CollectionService;
import org.icollectthing.service.ItemService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private final UserService userService;

    @Autowired
    private final ItemService itemService;

    @Autowired
    private final CollectionService collectionService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserController(UserService userService, ItemService itemService, CollectionService collectionService) {
        this.userService = userService;
        this.itemService = itemService;
        this.collectionService = collectionService;
    }

//    do i need it?
    @GetMapping("/")
    public ResponseEntity<List<UserDto>> getUsers(){

        List<User> users = userService.findAllUsers();

        List<UserDto> usersDtos = users.stream().map(UserDto::new).toList();

        return new ResponseEntity<List<UserDto>>(usersDtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id){
        User user = userService.findUserById(id);

        if (user == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<UserDto>(new UserDto(user), HttpStatus.OK);
    }

    @PostMapping("/")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<User> createUser(@Valid @RequestBody UserRegisterDto user){

        // at first it was though to create new User object in userService
        // but autowiring passwordEncoder there would create circular-reference issue
        // because SecurityConfig autowires userService
        User newUser = new User(
                user.getUsername(),
                user.getEmail(),
                passwordEncoder.encode(user.getPasswordRaw()),
                true,
                true,
                true,
                true
        );

        newUser.setRoles(List.of("USER"));

        User createdUser = userService.createUser(newUser);
        // TODO: Add more validations

        if (createdUser == null) {
            // could not create user (e.g. duplicate)
            // TODO: add actual message in response mb with  HttpHeaders headers = new HttpHeaders();
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        // user created
        // for now we don't edit it to use userdto, to easier debug
        return new ResponseEntity<User>(createdUser, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<User> updateUser(@PathVariable Long id, @Valid @RequestBody UserDto user) {
        log.debug("UPDATING USER: {}", id);
        log.debug("NEW INFO {}", user);

        User updatedUser = userService.updateUser(id, user).orElse(null);
        log.debug("after retrieving UPDATED USER {}", updatedUser);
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



    // https://www.baeldung.com/spring-boot-bean-validation#the-exceptionhandler-annotation
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        return errors;
    }

}
