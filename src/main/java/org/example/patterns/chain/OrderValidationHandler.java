package org.example.patterns.chain;

import lombok.Setter;
import org.example.model.Order;

@Setter
public abstract class OrderValidationHandler {
    protected OrderValidationHandler next;

    public void validate(Order order) {
        if (next != null) {
            next.validate(order);
        }
    }
}