package com.fundoonotes.config;

import com.fundoonotes.repository.UserRepository;
import com.fundoonotes.security.TokenUtil;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

class SecurityConfigTest {

    @Test
    void securityConfig_ShouldBeConfigurationWithSecurityFilterChainBean() throws NoSuchMethodException {
        assertTrue(SecurityConfig.class.isAnnotationPresent(Configuration.class));

        Method method = SecurityConfig.class.getDeclaredMethod(
                "securityFilterChain",
                HttpSecurity.class,
                TokenUtil.class,
                UserRepository.class
        );

        assertTrue(method.isAnnotationPresent(Bean.class));
        assertNotNull(new SecurityConfig());
    }
}
