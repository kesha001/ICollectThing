package org.icollectthing.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.icollectthing.model.dto.CollectionRequestDto;
import org.icollectthing.model.dto.ItemRequestDto;
import org.icollectthing.model.entity.Collection;
import org.icollectthing.model.entity.Item;
import org.icollectthing.model.entity.User;
import org.icollectthing.service.ItemService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ItemController.class)
public class ItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ItemService itemService;

    @BeforeEach
    public void setUp() {
        String name = "testName";
        String email = "testEmail";
        long idUser = 5;
        User user = new User(name, email);
        user.setId(idUser);

        long colId = 35;

        long itemId = 67;
        long wrongItemId = 9999;

        String itemname = "itemname";
        String itemdesc = "desc";

        Item item = new Item(itemname, itemdesc, idUser, colId);
        ItemRequestDto itemDto = new ItemRequestDto(itemname, itemdesc, idUser, colId);

        when(itemService.findItemById(itemId)).thenReturn(item);
        when(itemService.findItemById(wrongItemId)).thenReturn(null);

        when(itemService.updateItem(colId, itemDto)).thenReturn(item);
        when(itemService.updateItem(wrongItemId, itemDto)).thenReturn(null);

    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testGetItemByIdReturnsCorrectItem() throws Exception {
        long itemId = 67;
        long wrongItemId = 9999;
        String itemname = "itemname";

        mockMvc.perform(get("/api/items/{id}", itemId))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value(itemname));

        mockMvc.perform(get("/api/items/{id}", wrongItemId))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testPostItemCreatesItemCorrectly() throws Exception {
        // set up
        String itemname = "itemname";
        String itemdesc = "desc";
        long ownerId = 5;
        long colId = 35;
        ItemRequestDto newItem = new ItemRequestDto(
                itemname, itemdesc, ownerId, colId
        );
        Item createdItem = new Item(
                itemname, itemdesc, ownerId, colId
        );
        when(itemService.createItemInstance(newItem)).thenReturn(createdItem);
        when(itemService.createItem(createdItem)).thenReturn(createdItem);
        // set up end

        ObjectMapper mapper = new ObjectMapper();
        String createdItemjsonString = mapper.writeValueAsString(newItem);

        mockMvc.perform(post("/api/items/")
                        .with(csrf())
                        .content(createdItemjsonString)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value(itemname))
                .andExpect(jsonPath("$.owner.id").value(ownerId))
                .andExpect(jsonPath("$.collection.id").value(colId));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testPutItemUpdatesItemCorrectly() throws Exception {
        String itemname = "itemname";
        String itemdesc = "desc";
        long idUser = 5;
        long colId = 35;

        long itemId = 67;
        long wrongItemId = 9999;

        ItemRequestDto itemDto = new ItemRequestDto(itemname, itemdesc, idUser, colId);

        ObjectMapper mapper = new ObjectMapper();
        String updatedItemjsonString = mapper.writeValueAsString(itemDto);

        mockMvc.perform(put("/api/items/{id}", colId)
                        .with(csrf())
                        .content(updatedItemjsonString)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value(itemname))
                .andExpect(jsonPath("$.owner.id").value(idUser))
                .andExpect(jsonPath("$.collection.id").value(colId));

        mockMvc.perform(put("/api/items/{id}", wrongItemId)
                        .with(csrf())
                        .content(updatedItemjsonString)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    public void testDeleteItemCorrectly() throws Exception {
        long existingId = 5;
        long notExistingId = 9999;

        mockMvc.perform(delete("/api/items/{id}", existingId)
                        .with(csrf()))
                .andExpect(status().isNoContent());

        mockMvc.perform(delete("/api/items/{id}", notExistingId)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }
}
