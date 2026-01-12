package org.example.patterns.chain;

import lombok.extern.slf4j.Slf4j;
import org.example.model.Order;

@Slf4j
public class InventoryCheckHandler extends OrderValidationHandler {
    @Override
    public void validate(Order order) {
        log.info("[Chain] Checking inventory for amount: {}", order.getAmount());
        if (order.getAmount() <= 0) {
            throw new RuntimeException("Inventory Check Failed: Invalid amount");
        }
        super.validate(order);
    }
}