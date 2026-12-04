package com.fundoonotes.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;

import static org.junit.jupiter.api.Assertions.*;

class RabbitMqConfigTest {

    private RabbitMqConfig config;

    @BeforeEach
    void setUp() {
        config = new RabbitMqConfig();
    }

    @Test
    void reminderQueue_ShouldBeDurableWithExpectedName() {
        Queue queue = config.reminderQueue();

        assertEquals(RabbitMqConfig.REMINDER_QUEUE, queue.getName());
        assertTrue(queue.isDurable());
    }

    @Test
    void reminderExchange_ShouldBeDurableDirectExchange() {
        DirectExchange exchange = config.reminderExchange();

        assertEquals(RabbitMqConfig.REMINDER_EXCHANGE, exchange.getName());
        assertTrue(exchange.isDurable());
        assertFalse(exchange.isAutoDelete());
    }

    @Test
    void reminderBinding_ShouldBindQueueToExchangeWithRoutingKey() {
        Queue queue = config.reminderQueue();
        DirectExchange exchange = config.reminderExchange();

        Binding binding = config.reminderBinding(queue, exchange);

        assertEquals(RabbitMqConfig.REMINDER_QUEUE, binding.getDestination());
        assertEquals(RabbitMqConfig.REMINDER_EXCHANGE, binding.getExchange());
        assertEquals(RabbitMqConfig.REMINDER_ROUTING_KEY, binding.getRoutingKey());
        assertEquals(Binding.DestinationType.QUEUE, binding.getDestinationType());
    }
}
