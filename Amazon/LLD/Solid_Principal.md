# **SOLID Design Principles**

Benifits of using Solid Principles:
- Improves maintainability & testability.
- Reduces coupling.
- Improves extensibility. Safer feature additions.
- More reuse & smoother teamwork. Less technical debt over time.

## 1. S — Single Responsibility Principle (SRP)
A class should have only one reason to change.

In simple words, a class should have one responsibility.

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

What's wrong here?

The Order class is doing too many things:
1. Business calculations.
2. Database operations.
3. Email notifications.
4. Invoice generation.
Suppose the email provider changes. Why should we need to modify the Order class?

This creates unnecessary coupling.
Good example
Separate responsibilities into different classes.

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

"I would separate order calculation, persistence, notification and invoice generation because they have independent reasons to change. This improves maintainability, testability and reduces coupling."


When to apply: Almost every LLD problem, especially Order Management, Parking Lot and Booking Systems.

## O — Open/Closed Principle (OCP)

Definition: Software entities should be open for extension but closed for modification.

In simple words:

You should be able to introduce new functionality without continuously modifying existing working code.
Bad example
Suppose Amazon supports multiple payment methods.

class PaymentService {

    public void pay(String type) {

        if (type.equals("UPI")) {
            // UPI payment
        }
        else if (type.equals("CARD")) {
            // Card payment
        }
        else if (type.equals("WALLET")) {
            // Wallet payment
        }
    }
}

Now tomorrow Amazon introduces a new payment method: Pay Later.

You need to modify the existing class and add another condition.

As payment methods increase, this class becomes difficult to maintain.
Good example
Introduce an interface.

interface PaymentMethod {
    void pay(double amount);
}
Implement different payment methods.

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



Amazon interview explanation:

"I've used an abstraction for payment methods so that new payment providers can be introduced without modifying the core payment processing logic. This reduces regression risk and improves extensibility."

When to apply: Payment systems, delivery pricing, discounts, notification channels and shipping strategies.

## L — Liskov Substitution Principle (LSP)
Definition: Objects of a parent class should be replaceable with objects of its child classes without breaking the correctness of the program.

In simple words:

If class B extends class A, wherever A is expected, B should work correctly without unexpected behavior.
Bad example
Consider a basic bird hierarchy.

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

Throws an exception.

The child class violates the expected behavior of the parent class.

Good example
Separate flying behavior from general bird behavior.

abstract class Bird {
    public abstract void eat();
}

interface Flyable {
    void fly();
}

Now:
class Sparrow extends Bird implements Flyable {

    public void eat() {}

    public void fly() {
        System.out.println("Sparrow flying");
    }
}

class Penguin extends Bird {

    public void eat() {}
}

So basically moved only common functionality to Bird class and not mandatory one to an flyable interface that any bird can implement or not as per need.

Now only birds that can fly implement Flyable.

Amazon-related example
Imagine a delivery system:
- Normal delivery.
- Express delivery.
- Same-day delivery.
If all delivery options extend a common delivery contract, each should honor that contract.

For example, if the base contract promises a delivery tracking ID, a child implementation shouldn't unexpectedly return null or throw an unsupported-operation exception.


## - I — Interface Segregation Principle (ISP)
Definition: Clients should not be forced to depend on interfaces they don't use.

In simple words:

Prefer smaller, specific interfaces instead of one large interface containing unrelated methods.
Bad example
Imagine we have an interface for Amazon notification services

interface NotificationService {

    void sendEmail();

    void sendSMS();

    void sendPushNotification();
}

Now suppose we create an EmailNotificationService.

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

What's wrong?

EmailNotificationService is forced to implement SMS and push notification methods that it doesn't need.
Good example
Separate interfaces.

interface EmailSender {
    void sendEmail();
}

interface SmsSender {
    void sendSMS();
}

interface PushNotificationSender {
    void sendPushNotification();
}

Now implementations only implement the required interfaces.

class EmailNotificationService
        implements EmailSender {

    public void sendEmail() {
        // Send email
    }
}

class SmsNotificationService
        implements SmsSender {

    public void sendSMS() {
        // Send SMS
    }
}

Amazon interview explanation:

"I've divided the notification contract into smaller interfaces so implementations only depend on capabilities they actually require. This avoids unnecessary dependencies and makes implementations easier to test."

When to apply: Notification systems, payment gateways, seller applications, file storage and external service integrations.

## 5. D — Dependency Inversion Principle (DIP)

- High-level modules should not depend on low-level modules.
- Both should depend on abstractions.
- Abstractions should not depend on details.
In simple words:

Your business logic should depend on interfaces, not directly on specific implementations.

This is particularly important in Spring Boot applications.

Without DIP (tightly coupled design)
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

Problem:
- Window98Machine directly depends on the concrete Keyboard class.
- If you want to use a wireless keyboard or another type of keyboard, you need to modify the machine's implementation.

- High-level module (Window98Machine) depends directly on a low-level implementation (Keyboard).
Apply DIP using an interface
First, create an abstraction:

interface Keyboard {
    void type();
}

Implement it:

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

Now modify the machine:

class Window98Machine {

    private Keyboard keyboard;

    public Window98Machine(Keyboard keyboard) {
        this.keyboard = keyboard;
    }

    public void startTyping() {
        keyboard.type();
    }
}

Create the objects
public class Main {
    public static void main(String[] args) {

        Keyboard keyboard = new WirelessKeyboard();

        Window98Machine machine =
            new Window98Machine(keyboard);

        machine.startTyping();
    }
}

![alt text](image.png)

- DIP: High-level and low-level modules should depend on abstractions.
- DI (Dependency Injection): A technique to provide dependencies from outside rather than creating them internally.