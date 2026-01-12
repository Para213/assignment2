package org.example.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.example.model.Order;
import org.example.patterns.chain.*;
import org.example.patterns.command.PlaceOrderCommand;
import org.example.patterns.observer.NotificationService;
import org.example.patterns.strategy.*;
import org.example.repository.OrderRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    private OrderValidationHandler validationChain;

    @PostConstruct
    public void init() {
        // Build Chain: Inventory -> PaymentValidation
        InventoryCheckHandler inventory = new InventoryCheckHandler();
        PaymentValidationHandler paymentVal = new PaymentValidationHandler();
        inventory.setNext(paymentVal);
        this.validationChain = inventory;
    }

    public Order processOrder(Order order) {
        // Select Strategy
        PaymentStrategy strategy;
        if ("PAYPAL".equalsIgnoreCase(order.getPaymentMethod())) {
            strategy = new PayPalPayment();
        } else {
            strategy = new CreditCardPayment();
        }

        // Create & Execute Command
        PlaceOrderCommand command = new PlaceOrderCommand(
                order,
                validationChain,
                strategy,
                orderRepository,
                notificationService
        );

        command.execute();
        return order;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}