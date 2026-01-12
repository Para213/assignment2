package org.example.patterns.strategy;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        log.info("[Strategy] Processing Credit Card payment: ${}", amount);
    }
}