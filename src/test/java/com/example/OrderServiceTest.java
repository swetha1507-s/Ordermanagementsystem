package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {
    // This connects to the OrderService class in your OrderApp.java file
    OrderServiceTest service = new OrderServiceTest();

    @Test
    void testSuccess() { 
        assertEquals("SUCCESS: Order Placed. Remaining stock: 8", service.processOrder(2, true)); 
    }

    @Test
    void testFail() { 
        assertEquals("FAILURE: Out of Stock. Current stock: 10", service.processOrder(100, true)); 
    }
}