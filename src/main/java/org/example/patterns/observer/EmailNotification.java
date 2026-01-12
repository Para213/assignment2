package org.example.patterns.observer;

import lombok.extern.slf4j.Slf4j;
import org.example.model.Order;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailNotification implements OrderObserver {
    @Override
    public void update(Order order) {
        log.info("[Observer - Email] Sending email for Order #{}", order.getId());
    }
}