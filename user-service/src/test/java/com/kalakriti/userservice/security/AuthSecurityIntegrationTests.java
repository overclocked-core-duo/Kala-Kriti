package com.kalakriti.userservice.security;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kalakriti.sharedlibrary.dto.UserDto;
import com.kalakriti.sharedlibrary.dto.UserRegistrationRequest;
import com.kalakriti.sharedlibrary.enums.UserType;
import com.kalakriti.userservice.controller.AuthController;
import com.kalakriti.userservice.service.AuthService;

@WebMvcTest(AuthController.class)
@Import({SecurityConfig.class, AuthSecurityIntegrationTests.TestBeans.class})
class AuthSecurityIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

        @Autowired
        private AuthService authService;

    @Test
    void registerEndpointAllowsRequestsWithInvalidBearerToken() throws Exception {
        when(authService.register(any(UserRegistrationRequest.class))).thenReturn(
                new UserDto(1L, "john_doe", "john@example.com", UserType.CUSTOMER,
                        LocalDateTime.now(), LocalDateTime.now())
        );

        UserRegistrationRequest payload = new UserRegistrationRequest(
                "john_doe",
                "john@example.com",
                "superSecret",
                UserType.CUSTOMER
        );

        mockMvc.perform(post("/api/auth/register")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer invalid-token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isOk());
    }
        @TestConfiguration
        static class TestBeans {

                @Bean
                AuthService authService() {
                        return mock(AuthService.class);
                }

                @Bean
                JwtDecoder jwtDecoder() {
                        return mock(JwtDecoder.class);
                }
        }
}
