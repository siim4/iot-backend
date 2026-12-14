package com.smartroom.service;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {
    AuthService authService;

    @BeforeEach
    void setUp() {
        authService = new AuthService();
    }

    @Test
    void samePasswordShouldProduceDifferentHashes() {
        String password = "admin1234";
        
        assertNotEquals(authService.hash(password),
                authService.hash(password)
        );

    }
}
