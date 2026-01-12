package org.example.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders") // "order" is a reserved SQL keyword, so we use "orders"
@Data
@NoArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private Double amount;
    private String status; // PENDING, PROCESSED, FAILED
    private String paymentMethod; // CREDIT_CARD, PAYPAL

    // Convenience constructor
    public Order(String customerName, Double amount, String paymentMethod) {
        this.customerName = customerName;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = "PENDING";
    }
}