package org.example.patterns.strategy;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        log.info("[Strategy] Processing PayPal payment: ${}", amount);
    }
}