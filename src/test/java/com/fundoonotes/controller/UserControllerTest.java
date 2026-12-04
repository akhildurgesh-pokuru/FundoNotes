package com.fundoonotes.controller;

import com.fundoonotes.dto.request.EmailRequestDto;
import com.fundoonotes.dto.request.LoginRequestDto;
import com.fundoonotes.dto.request.ResetPasswordRequestDto;
import com.fundoonotes.dto.request.UpdateUserProfileRequestDto;
import com.fundoonotes.dto.request.UserRegisterRequestDto;
import com.fundoonotes.dto.response.LoginResponseDto;
import com.fundoonotes.dto.response.UserResponseDto;
import com.fundoonotes.service.AccountService;
import com.fundoonotes.service.UserService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserControllerTest {

    private UserService userService;
    private AccountService accountService;
    private UserController controller;

    @BeforeEach
    void setUp() {
        userService = mock(UserService.class);
        accountService = mock(AccountService.class);
        controller = new UserController(userService, accountService);
    }

    @Test
    void registerAndLogin_ShouldReturnExpectedResponses() {
        UserRegisterRequestDto regReq = new UserRegisterRequestDto(
                "Ravi", "Kumar", "ravi@example.com", "Password@123"
        );
        UserResponseDto userResp = new UserResponseDto(
                1L, "Ravi", "Kumar", "ravi@example.com", "Registered"
        );
        when(userService.register(regReq)).thenReturn(userResp);

        ResponseEntity<UserResponseDto> regResult = controller.register(regReq);
        assertEquals(HttpStatus.CREATED, regResult.getStatusCode());
        assertEquals(userResp, regResult.getBody());

        LoginRequestDto loginReq = new LoginRequestDto("ravi@example.com", "Password@123");
        LoginResponseDto loginResp = new LoginResponseDto("jwt", "Bearer", 86400L, "Success");
        when(userService.login(loginReq)).thenReturn(loginResp);

        ResponseEntity<LoginResponseDto> loginResult = controller.login(loginReq);
        assertEquals(HttpStatus.OK, loginResult.getStatusCode());
        assertEquals(loginResp, loginResult.getBody());
    }

    @Test
    void authCheckAndProfileEndpoints_ShouldReturnUserDetails() {
        ResponseEntity<Map<String, Object>> authResp = controller.checkAuthentication(1L);
        assertEquals(HttpStatus.OK, authResp.getStatusCode());
        assertEquals(1L, authResp.getBody().get("userId"));

        UserResponseDto profile = new UserResponseDto(1L, "Ravi", "Kumar", "ravi@example.com", "Profile");
        UpdateUserProfileRequestDto updateReq = new UpdateUserProfileRequestDto("Ravi", "K");

        when(userService.getProfile(1L)).thenReturn(profile);
        when(userService.updateProfile(1L, updateReq)).thenReturn(profile);

        assertEquals(HttpStatus.OK, controller.getProfile(1L).getStatusCode());
        assertEquals(HttpStatus.OK, controller.updateProfile(1L, updateReq).getStatusCode());
    }

    @Test
    void accountRecoveryEndpoints_ShouldDelegateToAccountService() {
        assertEquals(HttpStatus.OK, controller.verifyEmail("tok").getStatusCode());
        verify(accountService).verifyEmail("tok");

        EmailRequestDto emailReq = new EmailRequestDto("ravi@example.com");
        assertEquals(HttpStatus.OK, controller.resendVerification(emailReq).getStatusCode());
        verify(accountService).resendVerification("ravi@example.com");

        assertEquals(HttpStatus.OK, controller.forgotPassword(emailReq).getStatusCode());
        verify(accountService).forgotPassword("ravi@example.com");

        ResetPasswordRequestDto resetReq = new ResetPasswordRequestDto("tok", "NewPassword@123");
        assertEquals(HttpStatus.OK, controller.resetPassword(resetReq).getStatusCode());
        verify(accountService).resetPassword(resetReq);
    }
}
