package com.springpractice.loggersonar;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    OrderService order = new OrderService();

    @Test
    void testSuccessfulOrder() {
        assertTrue(order.placeOrder("Laptop", 2, 10));
    }

    @Test
    void testInsufficientStock() {
        assertFalse(order.placeOrder("Mobile", 15, 5));
    }

    @Test
    void testInvalidQuantity() {
        assertFalse(order.placeOrder("Keyboard", 0, 20));
    }
}