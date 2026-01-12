package org.example.patterns.chain;

import lombok.extern.slf4j.Slf4j;
import org.example.model.Order;

@Slf4j
public class PaymentValidationHandler extends OrderValidationHandler {
    @Override
    public void validate(Order order) {
        log.info("[Chain] Validating payment details...");
        if (order.getPaymentMethod() == null || order.getPaymentMethod().isEmpty()) {
            throw new RuntimeException("Validation Failed: Payment method required");
        }
        super.validate(order);
    }
}