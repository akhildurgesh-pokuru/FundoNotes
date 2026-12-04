package com.fundoonotes.service;

import com.fundoonotes.dto.request.UserRegisterRequestDto;
import com.fundoonotes.dto.response.UserResponseDto;
import com.fundoonotes.service.impl.UserServiceImpl;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Test
    void userServiceInterface_ShouldBeImplementedByUserServiceImpl() {
        assertTrue(UserService.class.isInterface());
        assertTrue(UserService.class.isAssignableFrom(UserServiceImpl.class));
    }

    @Test
    void userServiceContract_ShouldSupportUserOperations() {
        UserService service = mock(UserService.class);
        UserRegisterRequestDto req = new UserRegisterRequestDto(
                "Ravi", "Kumar", "ravi@example.com", "Password@123"
        );
        UserResponseDto resp = new UserResponseDto(
                1L, "Ravi", "Kumar", "ravi@example.com", "Registered"
        );

        when(service.register(req)).thenReturn(resp);

        assertEquals(resp, service.register(req));
        verify(service).register(req);
    }
}
