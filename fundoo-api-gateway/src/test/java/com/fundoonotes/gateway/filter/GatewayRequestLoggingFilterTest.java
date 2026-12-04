package com.fundoonotes.gateway.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpStatus;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class GatewayRequestLoggingFilterTest {

    private GatewayRequestLoggingFilter filter;

    @BeforeEach
    void setUp() {
        filter = new GatewayRequestLoggingFilter();
    }

    @Test
    void getOrder_ShouldReturnMinusOne() {
        assertEquals(-1, filter.getOrder());
    }

    @Test
    void filter_ShouldAddCorrelationIdHeaderAndInvokeChain() {
        MockServerWebExchange exchange = MockServerWebExchange.from(
                MockServerHttpRequest.get("/api/notes").build()
        );
        exchange.getResponse().setStatusCode(HttpStatus.OK);

        AtomicReference<ServerWebExchange> capturedExchange = new AtomicReference<>();
        GatewayFilterChain chain = updated -> {
            capturedExchange.set(updated);
            return Mono.empty();
        };

        filter.filter(exchange, chain).block();

        assertNotNull(capturedExchange.get());
        String requestId = capturedExchange.get().getRequest().getHeaders().getFirst("X-Request-Id");
        assertNotNull(requestId);
        assertFalse(requestId.isBlank());
    }
}
