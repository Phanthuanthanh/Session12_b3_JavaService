package com.example.b3.service;

import com.example.b3.exception.ResourceNotFoundException;
import com.example.b3.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
        orderService.addOrder(new Order(null, "Nguyen A", "Laptop", 1, 1500.0));
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        List<Order> orders = orderService.getAllOrders();
        assertFalse(orders.isEmpty());
        assertEquals(1, orders.size());
    }

    @Test
    void getOrderById_Found() {
        Order order = orderService.getOrderById(1L);
        assertNotNull(order);
        assertEquals(1L, order.getId());
        assertEquals("Nguyen A", order.getCustomerName());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        assertThrows(ResourceNotFoundException.class, () -> orderService.getOrderById(99L));
    }

    @Test
    void addOrder_Success() {
        Order newOrder = new Order(null, "Tran B", "Mouse", 2, 50.0);
        Order savedOrder = orderService.addOrder(newOrder);

        assertNotNull(savedOrder.getId());
        assertEquals(2L, savedOrder.getId());
        assertEquals(2, orderService.getAllOrders().size());
    }

    @Test
    void updateOrder_Success() {
        Order updateInfo = new Order(null, "Nguyen A VIP", "Laptop Gaming", 2, 3000.0);
        Order updatedOrder = orderService.updateOrder(1L, updateInfo);

        assertEquals("Nguyen A VIP", updatedOrder.getCustomerName());
        assertEquals(2, updatedOrder.getQuantity());
        assertEquals(3000.0, updatedOrder.getTotalAmount());
    }

    @Test
    void deleteOrder_RemovesElement() {
        orderService.deleteOrder(1L);
        assertTrue(orderService.getAllOrders().isEmpty());
    }
}