package com.fundoonotes.config;

import org.junit.jupiter.api.Test;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;

import static org.junit.jupiter.api.Assertions.*;

class RedisCacheConfigTest {

    @Test
    void redisCacheConfig_ShouldHaveConfigurationAndEnableCachingAnnotations() {
        assertTrue(RedisCacheConfig.class.isAnnotationPresent(Configuration.class));
        assertTrue(RedisCacheConfig.class.isAnnotationPresent(EnableCaching.class));
        assertNotNull(new RedisCacheConfig());
    }
}
