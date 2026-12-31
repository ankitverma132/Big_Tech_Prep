# SOLID Design Principles

SOLID principles improve maintainability, testability, and extensibility while reducing coupling.

## Table of Contents

- [1. Single Responsibility Principle](#1-single-responsibility-principle-srp)
- [2. Open/Closed Principle](#2-openclosed-principle-ocp)
- [3. Liskov Substitution Principle](#3-liskov-substitution-principle-lsp)
- [4. Interface Segregation Principle](#4-interface-segregation-principle-isp)
- [5. Dependency Inversion Principle](#5-dependency-inversion-principle-dip)

---

## 1. Single Responsibility Principle (SRP)

A class should have only one reason to change. In simple terms, each class should have one responsibility.

### Bad Example

```java
class Order {
    public void calculateTotal() {
        // Calculate order amount
    }

    public void saveOrder() {
        // Save order to database
    }

    public void sendEmail() {
        // Send confirmation email
    }

    public void generateInvoice() {
        // Generate invoice
    }
}
```

The `Order` class currently handles too many responsibilities:

1. Business calculations
2. Database operations
3. Email notifications
4. Invoice generation

If the email provider changes, the `Order` class would need modification even though email sending is unrelated to order behavior. This creates unnecessary coupling.

### Good Example

Separate responsibilities into classes with independent reasons to change.

```java
class Order {
    // Order details
}

class OrderCalculator {
    public double calculateTotal(Order order) {
        // Calculate total
        return 0;
    }
}

class OrderRepository {
    public void save(Order order) {
        // Save to database
    }
}

class EmailService {
    public void sendConfirmation(Order order) {
        // Send email
    }
}

class InvoiceGenerator {
    public void generate(Order order) {
        // Generate invoice
    }
}
```

> I would separate order calculation, persistence, notification, and invoice generation because they have independent reasons to change. This improves maintainability, testability, and reduces coupling.

**When to apply:** Almost every LLD problem, especially order management, parking lot, and booking systems.

---

## 2. Open/Closed Principle (OCP)

Software entities should be open for extension but closed for modification.

You should be able to add new functionality without continuously modifying existing, working code.

### Bad Example

Suppose an Amazon payment service supports several payment methods.

```java
class PaymentService {
    public void pay(String type) {
        if (type.equals("UPI")) {
            // UPI payment
        } else if (type.equals("CARD")) {
            // Card payment
        } else if (type.equals("WALLET")) {
            // Wallet payment
        }
    }
}
```

If Amazon adds `Pay Later`, the existing `PaymentService` must be modified and another condition must be added. As payment methods increase, the class becomes harder to maintain.

### Good Example

Introduce an interface and implement each payment method separately.

```java
interface PaymentMethod {
    void pay(double amount);
}

class UpiPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("UPI payment");
    }
}

class CardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Card payment");
    }
}

class WalletPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Wallet payment");
    }
}

PaymentMethod payment = new UpiPayment();
payment.pay(1000);
```

> I use an abstraction for payment methods so that new payment providers can be added without modifying the core payment processing logic. This reduces regression risk and improves extensibility.

**When to apply:** Payment systems, delivery pricing, discounts, notification channels, and shipping strategies.

---

## 3. Liskov Substitution Principle (LSP)

Objects of a parent class should be replaceable with objects of its child classes without breaking the correctness of the program.

In simple terms, if class `B` extends class `A`, `B` should work wherever `A` is expected without unexpected behavior.

### Bad Example

Consider a basic bird hierarchy.

```java
class Bird {
    public void fly() {
        System.out.println("Flying");
    }
}

class Sparrow extends Bird {
}

class Penguin extends Bird {
    @Override
    public void fly() {
        throw new UnsupportedOperationException(
            "Penguins cannot fly"
        );
    }
}

public void makeBirdFly(Bird bird) {
    bird.fly();
}

makeBirdFly(new Penguin());
```

This throws an exception because the child class violates the behavior expected by the parent class.

### Good Example

Separate flying behavior from general bird behavior.

```java
abstract class Bird {
    public abstract void eat();
}

interface Flyable {
    void fly();
}

class Sparrow extends Bird implements Flyable {
    public void eat() {
    }

    public void fly() {
        System.out.println("Sparrow flying");
    }
}

class Penguin extends Bird {
    public void eat() {
    }
}
```

Common behavior remains in `Bird`, while optional flight behavior is represented by `Flyable`. Only birds that can fly implement `Flyable`.

### Amazon-Related Example

A delivery system might support:

- Normal delivery
- Express delivery
- Same-day delivery

If all delivery options extend a common delivery contract, each implementation must honor that contract. For example, if the base contract promises a delivery tracking ID, a child implementation should not unexpectedly return `null` or throw an unsupported-operation exception.

---

## 4. Interface Segregation Principle (ISP)

Clients should not be forced to depend on interfaces they do not use.

Prefer smaller, specific interfaces instead of a large interface containing unrelated methods.

### Bad Example

An Amazon notification interface may require every implementation to support email, SMS, and push notifications.

```java
interface NotificationService {
    void sendEmail();
    void sendSMS();
    void sendPushNotification();
}

class EmailNotificationService
        implements NotificationService {
    public void sendEmail() {
        // Send email
    }

    public void sendSMS() {
        throw new UnsupportedOperationException();
    }

    public void sendPushNotification() {
        throw new UnsupportedOperationException();
    }
}
```

`EmailNotificationService` is forced to implement SMS and push notification methods that it does not need.

### Good Example

Separate the notification capabilities into focused interfaces.

```java
interface EmailSender {
    void sendEmail();
}

interface SmsSender {
    void sendSMS();
}

interface PushNotificationSender {
    void sendPushNotification();
}

class EmailNotificationService implements EmailSender {
    public void sendEmail() {
        // Send email
    }
}

class SmsNotificationService implements SmsSender {
    public void sendSMS() {
        // Send SMS
    }
}
```

> I divide notification contracts into smaller interfaces so implementations depend only on capabilities they actually require. This avoids unnecessary dependencies and makes implementations easier to test.

**When to apply:** Notification systems, payment gateways, seller applications, file storage, and external service integrations.

---

## 5. Dependency Inversion Principle (DIP)

- High-level modules should not depend on low-level modules.
- Both should depend on abstractions.
- Abstractions should not depend on implementation details.

In simple terms, business logic should depend on interfaces, not directly on specific implementations.

This principle is especially important in Spring applications.

### Bad Example

```java
class Keyboard {
    public void type() {
        System.out.println("Typing...");
    }
}

class Window98Machine {
    private Keyboard keyboard;

    public Window98Machine() {
        keyboard = new Keyboard();
    }
}
```

`Window98Machine` directly depends on the concrete `Keyboard` class:

- A wired or wireless keyboard would require a code change.
- The high-level module depends directly on a low-level implementation.

### Good Example

First, create an abstraction.

```java
interface Keyboard {
    void type();
}
```

Implement the abstraction:

```java
class WiredKeyboard implements Keyboard {
    public void type() {
        System.out.println("Wired keyboard typing");
    }
}

class WirelessKeyboard implements Keyboard {
    public void type() {
        System.out.println("Wireless keyboard typing");
    }
}
```

Then inject the abstraction into the machine.

```java
class Window98Machine {
    private Keyboard keyboard;

    public Window98Machine(Keyboard keyboard) {
        this.keyboard = keyboard;
    }

    public void startTyping() {
        keyboard.type();
    }
}
```

Create and use the objects:

```java
public class Main {
    public static void main(String[] args) {
        Keyboard keyboard = new WirelessKeyboard();
        Window98Machine machine =
            new Window98Machine(keyboard);

        machine.startTyping();
    }
}
```

![Dependency inversion and dependency injection](image.png)

### Dependency Inversion vs. Dependency Injection

- **Dependency Inversion Principle (DIP):** High-level and low-level modules should depend on abstractions.
- **Dependency Injection (DI):** Dependencies are provided from outside a class rather than being created internally.
