# Strategy Design Pattern

The Strategy pattern is a behavioral design pattern. It extracts interchangeable behavior into separate classes and allows a class to use the required behavior through composition.

## Table of Contents

- [Problem](#problem)
- [Solution](#solution)
- [Complete Java Example](#complete-java-example)
- [Changing Strategy at Runtime](#changing-strategy-at-runtime)
- [Advantages](#advantages)
- [UML Diagram](#uml-diagram)

---

## Problem

Consider these vehicle types:

- Sports vehicle
- Passenger vehicle
- Off-road vehicle

All vehicles may extend a common `Vehicle` class.

### Without the Strategy Pattern

The initial implementation might place the driving behavior in the parent class:

```java
class Vehicle {
    public void drive() {
        System.out.println("Normal driving");
    }
}

class SportsVehicle extends Vehicle {
}

class PassengerVehicle extends Vehicle {
}

class OffRoadVehicle extends Vehicle {
}
```

This approach causes several problems:

- Multiple vehicles may need the same driving behavior.
- Different vehicles may require different behavior.
- New behavior can require changes to existing classes.
- Implementation details are duplicated across the hierarchy.
- The driving behavior is tightly coupled to the vehicle classes.

---

## Solution

Separate the driving behavior from the vehicle classes.

### 1. Create a strategy interface

```java
interface DriveStrategy {
    void drive();
}
```

This interface defines a common contract for all driving strategies.

### 2. Implement the strategies

```java
class NormalDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Normal driving");
    }
}

class SportsDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Sports driving");
    }
}

class OffRoadDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Off-road driving");
    }
}
```

Each concrete strategy has its own implementation of `drive()`.

### 3. Add the strategy to the `Vehicle` class

```java
class Vehicle {
    private DriveStrategy driveStrategy;

    public Vehicle(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }

    public void drive() {
        driveStrategy.drive();
    }
}
```

Important relationships:

- `Vehicle` **HAS-A** `DriveStrategy`.
- `Vehicle` does not know which concrete strategy it is using.
- `Vehicle` depends on the `DriveStrategy` abstraction.

### 4. Configure strategies in child classes

```java
class SportsVehicle extends Vehicle {
    public SportsVehicle() {
        super(new SportsDriveStrategy());
    }
}

class PassengerVehicle extends Vehicle {
    public PassengerVehicle() {
        super(new NormalDriveStrategy());
    }
}

class OffRoadVehicle extends Vehicle {
    public OffRoadVehicle() {
        super(new OffRoadDriveStrategy());
    }
}
```

---

## Complete Java Example

```java
public class Main {
    public static void main(String[] args) {
        Vehicle sports = new SportsVehicle();
        sports.drive();

        Vehicle passenger = new PassengerVehicle();
        passenger.drive();

        Vehicle offRoad = new OffRoadVehicle();
        offRoad.drive();
    }
}
```

Output:

```text
Sports driving
Normal driving
Off-road driving
```

---

## Changing Strategy at Runtime

Add a setter to the `Vehicle` class:

```java
public void setDriveStrategy(DriveStrategy strategy) {
    this.driveStrategy = strategy;
}
```

The behavior can then be changed while the object is running:

```java
Vehicle vehicle = new PassengerVehicle();

vehicle.drive(); // Normal driving

vehicle.setDriveStrategy(new SportsDriveStrategy());

vehicle.drive(); // Sports driving
```

This flexibility allows a vehicle to change behavior without changing its concrete class.

---

## Advantages

| Concept | Application |
| --- | --- |
| Composition | `Vehicle` has a `DriveStrategy`. |
| Polymorphism | Every strategy implements `drive()` differently. |
| Open/Closed Principle | New strategies can be added without modifying existing strategies or vehicle logic. |
| Dependency Inversion | `Vehicle` depends on the `DriveStrategy` interface. |
| Code reuse | Multiple vehicles can reuse the same strategy. |
| Runtime flexibility | Behavior can be changed dynamically. |

> The Strategy pattern encapsulates interchangeable behaviors into separate classes and allows the client to select or change the behavior without modifying the class that uses it.

---

## UML Diagram

![Strategy pattern UML diagram](image-1.png)
