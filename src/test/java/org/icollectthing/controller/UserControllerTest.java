package org.icollectthing.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.icollectthing.config.SecurityConfig;
import org.icollectthing.model.dto.UserDto;
import org.icollectthing.model.dto.UserRegisterDto;
import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.User;
import org.icollectthing.service.CollectionService;
import org.icollectthing.service.CustomUserDetailsService;
import org.icollectthing.service.ItemService;
import org.icollectthing.service.UserService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Profile;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private ItemService itemService;

    @MockitoBean
    private CollectionService collectionService;

    @MockitoBean
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    public void setUp() {
        String name = "testName";
        String email = "testEmail";
        long id = 5;
        long wrongId = 9999;
        User user = new User(name, email);
        user.setId(id);
        when(userService.findUserById(id)).thenReturn(user);
        when(userService.findUserById(wrongId)).thenReturn(null);

        UserDto existingUser = new UserDto(user);
        when(userService.updateUser(id, existingUser)).thenReturn(Optional.of(user));
        when(userService.updateUser(wrongId, existingUser)).thenReturn(Optional.empty());

        when(userService.deleteUserById(id)).thenReturn(true);
        when(userService.deleteUserById(wrongId)).thenReturn(false);

        Collection user5Collection = new Collection("collectionname", "desc", id);
        when(collectionService.findCollectionsByUserId(id)).thenReturn(List.of(user5Collection));
        // in the thought tests we should not get this because wrongId should be null user
        when(collectionService.findCollectionsByUserId(wrongId)).thenReturn(List.of());

    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testGetUserByIdReturnsCorrectUser() throws Exception {
        long id1 = 5;
        long idNull = 9999;
        mockMvc.perform(get("/api/users/{id}", id1))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.username").value("testName"));

        mockMvc.perform(get("/api/users/{id}", idNull))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    public void testPostUserCreatesCorrectUser() throws Exception {
        // SetUp mock service
        String registerName = "registerName";
        String registerEmail = "registerEmail";
        String registerPass = "pass";
        String exitingEmail = "exitingEmail";

        UserRegisterDto userRegisterDto =
                new UserRegisterDto(registerName, registerEmail, registerPass, registerPass);
        UserRegisterDto existingUserDto =
                new UserRegisterDto(registerName, exitingEmail, registerPass, registerPass);

        User registeredUser = new User(registerName, registerEmail);
        User exitingUser = new User(registerName, exitingEmail);

        when(userService.createUserInstance(userRegisterDto)).thenReturn(registeredUser);
        when(userService.createUserInstance(existingUserDto)).thenReturn(exitingUser);

        when(userService.createUser(registeredUser)).thenReturn(registeredUser);
        when(userService.createUser(exitingUser)).thenReturn(null);
        // setUp end

        ObjectMapper mapper = new ObjectMapper();
        String registeredUserjsonString = mapper.writeValueAsString(userRegisterDto);
        String exitingUserjsonString = mapper.writeValueAsString(existingUserDto);

        // Created when all is good
        mockMvc.perform(post("/api/users/")
                        .with(csrf())
                        .content(registeredUserjsonString)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.username").value("registerName"));

        // Bad request when email exists
        mockMvc.perform(post("/api/users/")
                        .with(csrf())
                        .content(exitingUserjsonString)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    public void testPutUserUpdatesUserCorrectly() throws Exception {
        long existingId = 5;
        long notExistingId = 9999;

        String name = "testName";
        String email = "testEmail";

        UserDto existingUser = new UserDto(name, email);
        ObjectMapper mapper = new ObjectMapper();
        String exitingUserjsonString = mapper.writeValueAsString(existingUser);

        mockMvc.perform(put("/api/users/{id}", existingId)
                        .with(csrf())
                        .content(exitingUserjsonString)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.username").value("testName"));

        mockMvc.perform(put("/api/users/{id}", notExistingId)
                        .with(csrf())
                        .content(exitingUserjsonString)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

        // empty content should also return bad request
        mockMvc.perform(put("/api/users/{id}", existingId)
                        .with(csrf())
                        .content("{}")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }


    @Test
    @WithMockUser(roles = {"ADMIN"})
    public void testDeletesUserCorrectly() throws Exception {
        long existingId = 5;
        long notExistingId = 9999;

        mockMvc.perform(delete("/api/users/{id}", existingId)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        mockMvc.perform(delete("/api/users/{id}", notExistingId)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    public void testGetUsersCollectionsCorrectly() throws Exception {
        long existingId = 5;
        long notExistingId = 9999;

        mockMvc.perform(get("/api/users/{id}/collections", existingId))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.collections", hasSize(1)));

        mockMvc.perform(get("/api/users/{id}/collections", notExistingId))
                .andExpect(status().isNotFound());
    }
}
