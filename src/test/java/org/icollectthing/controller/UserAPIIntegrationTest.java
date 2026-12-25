//package org.icollectthing.controller;
//
//import org.icollectthing.configuration.CustomSecurityTestConfig;
//import org.icollectthing.model.dto.UserDto;
//import org.icollectthing.model.entity.User;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.web.server.LocalServerPort;
//import org.springframework.context.annotation.Import;
//import org.springframework.context.annotation.Profile;
//import org.springframework.core.ParameterizedTypeReference;
//import org.springframework.security.test.context.support.WithUserDetails;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.web.servlet.client.RestTestClient;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//import java.util.List;
//
//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//@ActiveProfiles("Integration-test")
//@Import(CustomSecurityTestConfig.class)
//public class UserAPIIntegrationTest {
//    @LocalServerPort
//    private int port;
//
//    private RestTestClient client;
//
//    @BeforeEach
//    public void setup() {
//        client = RestTestClient.bindToServer()
//                .baseUrl("http://localhost:" + port)
//                .defaultHeader("Authorization", "")
//                .build();
//    }
//
//    @Test
//    public void testGetAllUsers() {
//        String adminUserBase64 = "Basic RGFsbzpwYXNzd29yZA==";
//        List<User> users = client.get()
//                .uri("/api/users/")
//                .header("Authorization", adminUserBase64)
//                .exchange()
//                .expectStatus().isOk()
//                .expectBody(new ParameterizedTypeReference<List<User>>() {})
//                .returnResult()
//                // this one works only with expect body
//                .getResponseBody();
//
//        assertNotNull(users);
//        assertEquals(2, users.size());
//
//        client.get()
//                .uri("/api/users/")
//                .header("Authorization", "")
//                .exchange()
//                .expectStatus().isUnauthorized();
//    }
//}
