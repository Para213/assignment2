package org.example.patterns.command;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.model.Order;
import org.example.patterns.chain.OrderValidationHandler;
import org.example.patterns.observer.NotificationService;
import org.example.patterns.strategy.PaymentStrategy;
import org.example.repository.OrderRepository;

@Slf4j
@AllArgsConstructor
public class PlaceOrderCommand implements OrderCommand {

    private final Order order;
    private final OrderValidationHandler validationChain;
    private final PaymentStrategy paymentStrategy;
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    @Override
    public void execute() {
        try {
            log.info("--- [Command] Start Execution ---");

            // 1. Chain
            validationChain.validate(order);

            // 2. Strategy
            paymentStrategy.pay(order.getAmount());

            // 3. Save to H2
            order.setStatus("PROCESSED");
            Order savedOrder = orderRepository.save(order);

            // 4. Observer
            notificationService.notifyObservers(savedOrder);

            log.info("--- [Command] End Execution ---");

        } catch (Exception e) {
            log.error("Command failed: {}", e.getMessage());
            order.setStatus("FAILED");
            orderRepository.save(order);
        }
    }
}