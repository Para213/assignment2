package org.example.patterns.observer;

import lombok.extern.slf4j.Slf4j;
import org.example.model.Order;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SMSNotification implements OrderObserver {
    @Override
    public void update(Order order) {
        log.info("[Observer - SMS] Sending SMS for Order #{}", order.getId());
    }
}