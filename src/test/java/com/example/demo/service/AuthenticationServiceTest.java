package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.util.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthenticationServiceTest {

    @InjectMocks
    private AuthenticationService authenticationService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private JwtUtil jwtUtil;

    private User mockUser;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");
        mockUser.setPassword("password123");
    }

    @Test
    void testValidateCredentials_Success() {
        when(userRepository.findByUsername("testuser")).thenReturn(mockUser);
        boolean isValid = authenticationService.validateCredentials("testuser", "password123");
        assertTrue(isValid);
        verify(userRepository, times(1)).findByUsername("testuser");
    }

    @Test
    void testValidateCredentials_Failure_InvalidPassword() {
        when(userRepository.findByUsername("testuser")).thenReturn(mockUser);
        boolean isValid = authenticationService.validateCredentials("testuser", "wrongpassword");
        assertFalse(isValid);
        verify(userRepository, times(1)).findByUsername("testuser");
    }

    @Test
    void testValidateCredentials_Failure_UserNotFound() {
        when(userRepository.findByUsername("unknownuser")).thenReturn(null);
        boolean isValid = authenticationService.validateCredentials("unknownuser", "password123");
        assertFalse(isValid);
        verify(userRepository, times(1)).findByUsername("unknownuser");
    }

    @Test
    void testGenerateToken() {
        when(jwtUtil.generateToken(mockUser)).thenReturn("mockedToken");
        String token = authenticationService.generateToken(mockUser);
        assertNotNull(token);
        assertEquals("mockedToken", token);
        verify(jwtUtil, times(1)).generateToken(mockUser);
    }

    @Test
    void testValidateToken_Success() {
        when(jwtUtil.validateToken("validToken", mockUser)).thenReturn(true);
        boolean isValid = authenticationService.validateToken("validToken", mockUser);
        assertTrue(isValid);
        verify(jwtUtil, times(1)).validateToken("validToken", mockUser);
    }

    @Test
    void testValidateToken_Failure() {
        when(jwtUtil.validateToken("invalidToken", mockUser)).thenReturn(false);
        boolean isValid = authenticationService.validateToken("invalidToken", mockUser);
        assertFalse(isValid);
        verify(jwtUtil, times(1)).validateToken("invalidToken", mockUser);
    }
}