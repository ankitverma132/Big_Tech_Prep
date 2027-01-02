# **Observer Design Pattern & Youtube Notification System**

The Observer Pattern is a behavioural design pattern where one object (Subject) maintains a list of dependent objects (Observers) and automatically notifies them whenever its state changes.

One object changes → multiple objects get notified automatically.

## Real-world examples

### YouTube subscription
Imagine you subscribe to a YouTube channel.

- A channel is the Subject.
- You and other subscribers are Observers.
- When the channel uploads a video, all subscribers get notified.
- The channel doesn't need to know how each subscriber handles notifications.

### Back-in-stock alerts
Shopping websites can notify customers when an out-of-stock item is available again.

## Subject and Observer abstractions
- Subject – maintains observers and notifies them.
- Observer – defines how an observer receives updates.

## Problem without Observer Pattern
Suppose we build a YouTube channel:

```java
class YouTubeChannel {

    public void uploadVideo(String video) {
        System.out.println("New video: " + video);

        // Notify subscribers
        // Send email
        // Send push notification
        // Send SMS
    }
}
```

Problems:

- Channel becomes tightly coupled with notification services.
- Adding a new notification mechanism requires modifying the channel.
- Difficult to maintain and extend.

## Example – Stock Notification System

- **Observables:** `Iphone16Stock`, `PocoV7Stock`
- **Observers:** `EmailAlertObserver`, `SmsAlertObserver`

### UML Class Diagram

![Observer pattern UML class diagram](image-2.png)

### Core Java Logic

#### Step 1: `StockObservable` interface

```java
interface StockObservable {

    void addObserver(StockObserver observer);

    void removeObserver(StockObserver observer);

    void notifyObservers();

    void setStockCount(int count);

    String getProductName();
}
```

#### Step 2: `StockObserver` interface

```java
interface StockObserver {

    void update(String productName, int count);

    void addObservable(StockObservable observable);

    void removeObservable(StockObservable observable);
}
```

#### Step 3: Concrete observable – iPhone 16

```java
import java.util.*;

class Iphone16Stock implements StockObservable {

    private int stockQuantity = 0;

    private List<StockObserver> observers = new ArrayList<>();

    @Override
    public void addObserver(StockObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(StockObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (StockObserver observer : observers) {
            observer.update(getProductName(), stockQuantity);
        }
    }

    @Override
    public void setStockCount(int count) {

        boolean wasOutOfStock = stockQuantity == 0;

        stockQuantity = count;

        if (wasOutOfStock && count > 0) {
            notifyObservers();
        }
    }

    @Override
    public String getProductName() {
        return "iPhone 16";
    }
}
```

#### Step 4: Concrete observable – Poco V7

```java
import java.util.*;

class PocoV7Stock implements StockObservable {

    private int stockQuantity = 0;

    private List<StockObserver> observers = new ArrayList<>();

    @Override
    public void addObserver(StockObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(StockObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (StockObserver observer : observers) {
            observer.update(getProductName(), stockQuantity);
        }
    }

    @Override
    public void setStockCount(int count) {

        boolean wasOutOfStock = stockQuantity == 0;

        stockQuantity = count;

        if (wasOutOfStock && count > 0) {
            notifyObservers();
        }
    }

    @Override
    public String getProductName() {
        return "Poco V7";
    }
}
```

#### Step 5: Email observer

```java
import java.util.*;

class EmailAlertObserver implements StockObserver {

    private String emailId;

    private List<StockObservable> observables =
            new ArrayList<>();

    public EmailAlertObserver(String emailId) {
        this.emailId = emailId;
    }

    @Override
    public void update(String productName, int count) {
        System.out.println(
            "Email sent to " + emailId +
            " : " + productName +
            " is available. Stock: " + count
        );
    }

    @Override
    public void addObservable(StockObservable observable) {

        if (!observables.contains(observable)) {
            observables.add(observable);
            observable.addObserver(this);
        }
    }

    @Override
    public void removeObservable(StockObservable observable) {

        if (observables.remove(observable)) {
            observable.removeObserver(this);
        }
    }
}
```

#### Step 6: SMS observer

```java
import java.util.*;

class SmsAlertObserver implements StockObserver {

    private String phoneNumber;

    private List<StockObservable> observables =
            new ArrayList<>();

    public SmsAlertObserver(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(String productName, int count) {
        System.out.println(
            "SMS sent to " + phoneNumber +
            " : " + productName +
            " is available. Stock: " + count
        );
    }

    @Override
    public void addObservable(StockObservable observable) {

        if (!observables.contains(observable)) {
            observables.add(observable);
            observable.addObserver(this);
        }
    }

    @Override
    public void removeObservable(StockObservable observable) {

        if (observables.remove(observable)) {
            observable.removeObserver(this);
        }
    }
}
```

#### Step 7: Main class – testing

```java
public class Main {

    public static void main(String[] args) {

        // Create observables
        StockObservable iphone = new Iphone16Stock();
        StockObservable poco = new PocoV7Stock();

        // Create observers
        StockObserver ankitEmailObserver =
            new EmailAlertObserver("ankit@gmail.com");

        StockObserver shivaniSmsObserver =
            new SmsAlertObserver("9876543210");

        // Ankit subscribes to both products
        ankitEmailObserver.addObservable(iphone);
        ankitEmailObserver.addObservable(poco);

        // Shivani subscribes only to iPhone
        shivaniSmsObserver.addObservable(iphone);

        // Update stock
        System.out.println("iPhone stock update:");
        iphone.setStockCount(10);

        System.out.println("\nPoco stock update:");
        poco.setStockCount(5);

        // Ankit unsubscribes from iPhone
        ankitEmailObserver.removeObservable(iphone16Stock);
    }
}
```

### Expected Output

```text
iPhone stock update:
Email sent to ankit@gmail.com : iPhone 16 is available. Stock: 10
SMS sent to 9876543210 : iPhone 16 is available. Stock: 10
Poco stock update:
Email sent to ankit@gmail.com : Poco V7 is available. Stock:
```

## Execution Flow

- Create product observables.
- Create customer observer objects.
- Customers subscribe to products.
- The observer stores the observable in its subscription list.
- The observable registers that observer in its observer list.
- Stock quantity changes.
- If stock transitions from zero to available, the observable calls `notifyObservers()`.
- Every registered observer receives the update.

## SOLID Principles

- **OCP:** New notification types can be introduced by implementing `StockObserver`, without modifying the existing stock classes.
- **DIP:** Concrete observables depend on the `StockObserver` abstraction, not specific email or SMS classes.
- **SRP:** Stock management and notification delivery are separate responsibilities.

## Suppose Ankit creates an account on YouTube. He provides:

- Email: ankit@gmail.com
- Phone: 9876543210

You can create two observer objects:

```java
EmailAlertObserver emailObserver =
    new EmailAlertObserver("ankit@gmail.com");

SmsAlertObserver smsObserver =
    new SmsAlertObserver("9876543210");
```

### Manage subscriptions centrally
You can subscribe both observers to different products:

```java
// Subscribe to iPhone
emailObserver.addObservable(iphone16Stock);
smsObserver.addObservable(iphone16Stock);

// Subscribe to Poco
emailObserver.addObservable(pocoV7Stock);
smsObserver.addObservable(pocoV7Stock);
```

Now Ankit receives both email and SMS notifications for both products.

```java
smsObserver.removeObservable(iphone16Stock);
```

