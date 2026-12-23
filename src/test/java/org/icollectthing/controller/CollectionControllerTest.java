package org.icollectthing.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.icollectthing.config.SecurityConfig;
import org.icollectthing.model.dto.CollectionRequestDto;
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

@WebMvcTest(CollectionController.class)
public class CollectionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CollectionService collectionService;

    @BeforeEach
    public void setUp() {
        String name = "testName";
        String email = "testEmail";
        long id = 5;
        User user = new User(name, email);
        user.setId(id);

        long colId = 35;
        long wrongColId = 9999;
        String colname = "collectionname";
        String coldesc = "desc";
        Collection user5Collection = new Collection(colname, coldesc, id);
        CollectionRequestDto user5CollectionDto = new CollectionRequestDto(colname, coldesc, id);

        when(collectionService.findCollectionById(id)).thenReturn(user5Collection);
        when(collectionService.findCollectionById(wrongColId)).thenReturn(null);

        when(collectionService.updateCollection(colId, user5CollectionDto)).thenReturn(user5Collection);
        when(collectionService.updateCollection(wrongColId, user5CollectionDto)).thenReturn(null);

    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testGetCollectionByIdReturnsCorrectCollection() throws Exception {
        long id1 = 5;
        long idNull = 9999;
        mockMvc.perform(get("/api/collections/{id}", id1))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("collectionname"));

        mockMvc.perform(get("/api/collections/{id}", idNull))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testPostCollectionCreatesCollectionCorrectly() throws Exception {
        // set up
        String createCollectionName = "colname";
        String createCollectionDescription = "coldesc";
        long createCollectionOwnerId = 3;
        CollectionRequestDto newCollection = new CollectionRequestDto(
                createCollectionName, createCollectionDescription, createCollectionOwnerId
        );
        Collection createdCollection = new Collection(
                createCollectionName, createCollectionDescription, createCollectionOwnerId
        );
        when(collectionService.createCollectionInstance(newCollection)).thenReturn(createdCollection);
        when(collectionService.createCollection(createdCollection)).thenReturn(createdCollection);
        // set up end

        ObjectMapper mapper = new ObjectMapper();
        String createdCollectionjsonString = mapper.writeValueAsString(newCollection);

        mockMvc.perform(post("/api/collections/")
                        .with(csrf())
                        .content(createdCollectionjsonString)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value(createCollectionName))
                .andExpect(jsonPath("$.owner.id").value(createCollectionOwnerId));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testPutCollectionUpdatesCollectionCorrectly() throws Exception {
        long id = 5;

        long colId = 35;
        long wrongColId = 9999;
        String colname = "collectionname";
        String coldesc = "desc";

        CollectionRequestDto user5CollectionDto = new CollectionRequestDto(colname, coldesc, id);

        ObjectMapper mapper = new ObjectMapper();
        String updatedCollectionjsonString = mapper.writeValueAsString(user5CollectionDto);

        mockMvc.perform(put("/api/collections/{id}", colId)
                        .with(csrf())
                        .content(updatedCollectionjsonString)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value(colname))
                .andExpect(jsonPath("$.owner.id").value(id));

        mockMvc.perform(put("/api/collections/{id}", wrongColId)
                        .with(csrf())
                        .content(updatedCollectionjsonString)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    public void testDeleteCollectionCorrectly() throws Exception {
        long existingId = 5;
        long notExistingId = 9999;

        mockMvc.perform(delete("/api/collections/{id}", existingId)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        mockMvc.perform(delete("/api/collections/{id}", notExistingId)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }

}
