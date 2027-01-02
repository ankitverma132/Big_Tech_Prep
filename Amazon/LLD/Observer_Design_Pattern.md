# **Observer Design Pattern**


The Observer Pattern is a behavioural design pattern where one object (Subject) maintains a list of dependent objects (Observers) and automatically notifies them whenever its state changes.

One object changes → multiple objects get notified automatically.


## Real-world example: 
### YouTube subscription
Imagine you subscribe to a YouTube channel.
- A channel is the Subject.
- You and other subscribers are Observers.
- When the channel uploads a video, all subscribers get notified.
- The channel doesn't need to know how each subscriber handles notifications.

### On shopping websites, an item is out of stock and we do notify me

## We introduce two abstractions:
- Subject – maintains observers and notifies them.
- Observer – defines how an observer receives updates.

## Problem without Observer Pattern
Suppose we build a YouTube channel:

class YouTubeChannel {

    public void uploadVideo(String video) {
        System.out.println("New video: " + video);

        // Notify subscribers
        // Send email
        // Send push notification
        // Send SMS
    }
}

Problems:
- Channel becomes tightly coupled with notification services.
- Adding a new notification mechanism requires modifying the channel.
- Difficult to maintain and extend.


## Example – Stock Notification System

Observables: Iphone16Stock, PocoV7Stock

Observers: EmailAlertObserver, SmsAlertObserver

UML Class Diagram

@startuml
interface StockObservable {
  +addObserver(observer)
  +removeObserver(observer)
  +notifyObservers()
  +setStockCount(count)
}

interface StockObserver {
  +update(productName, count)
  +addObservable(observable)
  +removeObservable(observable)
}

class Iphone16Stock
class PocoV7Stock
class EmailAlertObserver
class SmsAlertObserver

StockObservable <|.. Iphone16Stock
StockObservable <|.. PocoV7Stock
StockObserver <|.. EmailAlertObserver
StockObserver <|.. SmsAlertObserver

StockObservable "1" -- "0..*" StockObserver
StockObserver "0..*" -- "0..*" StockObservable
@enduml

