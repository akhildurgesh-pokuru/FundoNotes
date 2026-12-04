package com.fundoonotes.gateway.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.gateway.route.Route;
import org.springframework.cloud.gateway.route.RouteLocator;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class GatewayRoutesConfigTest {

    @Autowired
    private RouteLocator routeLocator;

    @Test
    void fundooRoutes_ShouldDefineFundooApiRoute() {
        List<Route> routes = routeLocator.getRoutes().collectList().block();

        assertNotNull(routes);
        assertTrue(routes.stream().anyMatch(route ->
                "fundoo-api-route".equals(route.getId())
                        && "http://localhost:8080".equals(route.getUri().toString())
        ));
    }
}
