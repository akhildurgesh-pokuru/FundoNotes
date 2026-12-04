package com.fundoonotes.service;

import com.fundoonotes.dto.request.ResetPasswordRequestDto;
import com.fundoonotes.entity.User;
import com.fundoonotes.service.impl.AccountServiceImpl;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AccountServiceTest {

    @Test
    void accountServiceInterface_ShouldBeImplementedByAccountServiceImpl() {
        assertTrue(AccountService.class.isInterface());
        assertTrue(AccountService.class.isAssignableFrom(AccountServiceImpl.class));
    }

    @Test
    void accountServiceContract_ShouldSupportAllAccountOperations() {
        AccountService service = mock(AccountService.class);
        User user = new User();
        ResetPasswordRequestDto resetDto = new ResetPasswordRequestDto("tok", "Password@123");

        service.sendRegistrationVerification(user);
        service.verifyEmail("tok");
        service.resendVerification("a@b.com");
        service.forgotPassword("a@b.com");
        service.resetPassword(resetDto);

        verify(service).sendRegistrationVerification(user);
        verify(service).verifyEmail("tok");
        verify(service).resendVerification("a@b.com");
        verify(service).forgotPassword("a@b.com");
        verify(service).resetPassword(resetDto);
    }
}
