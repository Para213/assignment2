# Behavioral Design Patterns - Order Processing System

This project is a Spring Boot application designed to demonstrate the implementation of four key Behavioral Design Patterns: Strategy, Chain of Responsibility, Command, and Observer.

The application simulates an e-commerce order processing flow, handling validation, payment processing, data persistence, and notifications through a layered architecture.

## Overview

The system exposes a REST API to place and retrieve orders. When an order is placed, it goes through the following lifecycle:

1.  **Validation:** Checked against inventory and payment method validity.
2.  **Processing:** Payment is executed using the selected provider.
3.  **Persistence:** The order is saved to an in-memory H2 database.
4.  **Notification:** Observers (Email, SMS services) are notified of the status change.

## Design Patterns Implemented

### 1. Chain of Responsibility
**Location:** `src/main/java/org/example/patterns/chain`
**Purpose:** Decouples the sender of a request from its receivers by giving more than one object a chance to handle the request.
**Implementation:**
*   `OrderValidationHandler`: Abstract base class.
*   `InventoryCheckHandler`: Validates if the order amount is positive.
*   `PaymentValidationHandler`: Checks if a valid payment method is provided.
*   The handlers are linked in the Service layer (`Inventory -> Payment`).

### 2. Strategy Pattern
**Location:** `src/main/java/org/example/patterns/strategy`
**Purpose:** Defines a family of algorithms, encapsulates each one, and makes them interchangeable.
**Implementation:**
*   `PaymentStrategy`: Interface defining the `pay()` method.
*   `CreditCardPayment`: Implementation for credit card processing.
*   `PayPalPayment`: Implementation for PayPal processing.
*   The strategy is selected at runtime based on the `paymentMethod` field in the request.

### 3. Command Pattern
**Location:** `src/main/java/org/example/patterns/command`
**Purpose:** Encapsulates a request as an object, allowing parameterization of clients with queues, requests, and operations.
**Implementation:**
*   `OrderCommand`: Interface.
*   `PlaceOrderCommand`: Encapsulates the entire workflow (Validate -> Pay -> Save -> Notify). This decouples the Controller/Service from the complex business logic execution.

### 4. Observer Pattern
**Location:** `src/main/java/org/example/patterns/observer`
**Purpose:** Defines a one-to-many dependency between objects so that when one object changes state, all its dependents are notified automatically.
**Implementation:**
*   `NotificationService`: The subject that holds the list of observers.
*   `EmailNotification` & `SMSNotification`: Concrete observers that react when an order is successfully processed.

## Technologies Used

*   Java 17
*   Spring Boot 3.x (Web)
*   Spring Data JPA
*   H2 Database (In-memory)
*   Lombok
*   Maven

## How to Run

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/Para213/assignment2.git
    cd assignment2
    ```

2.  **Run the application (Windows):**
    ```cmd
    .\mvnw.cmd spring-boot:run
    ```

3.  **Run the application (Linux/Mac):**
    ```bash
    ./mvnw spring-boot:run
    ```

The application will start on `http://localhost:8080`.

## API Usage

### 1. Place an Order
**Endpoint:** `POST /api/orders`
**Content-Type:** `application/json`

**Example Payload (Credit Card):**
```json
{
  "customerName": "Alice Smith",
  "amount": 150.00,
  "paymentMethod": "CREDIT_CARD"
}
```

## API Usage

### 2. Get All Orders
**Endpoint:** `GET /api/orders`
**Content-Type:** `application/json`

**Example Payload (Credit Card):**
```
curl http://localhost:8080/api/orders
```
