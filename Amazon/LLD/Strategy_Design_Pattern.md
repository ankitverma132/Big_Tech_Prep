# **Strategy Design Pattern & Example**

Strategy is a behavioural design pattern.
Instead of hardcoding behaviour inside a class, we extract that behaviour into separate classes and inject whichever behaviour we need.

## What problem does it solve?
Let's take your Vehicle example.

We have three types of vehicles:
- Sports Vehicle
- Passenger Vehicle
- Off-road Vehicle
All three extend a common Vehicle class.

Without Strategy Pattern
Initially, we might implement drive() in the parent class:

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

This works, but imagine:
- Multiple vehicles need sports driving.
- Multiple vehicles need off-road driving.
- New driving behaviours are introduced.
- Different vehicles need to share or switch behaviours.

We start duplicating code across classes.

Vehical can have duplicate code because they will provide same implementation for driver method.

**The actual problem is that driving behaviour is tightly coupled to vehicle classes.**

### Solution using Strategy Pattern
We separate driving behaviour from vehicle classes.
Step 1: Create a strategy interface
interface DriveStrategy {
    void drive();
}

This defines a common contract for all driving strategies.
Step 2: Implement different strategies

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

Each class has its own driving algorithm.
Step 3: Create the parent Vehicle class
Instead of implementing driving behaviour directly, Vehicle uses a DriveStrategy.

class Vehicle {

    private DriveStrategy driveStrategy;

    public Vehicle(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }

    public void drive() {
        driveStrategy.drive();
    }
}

Notice:
- Vehicle HAS-A DriveStrategy.
- Vehicle doesn't know which concrete strategy it is using.
- It only knows the DriveStrategy interface.

Step 4: Create child vehicle classes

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

Test the implementation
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

### Bonus: Change strategy at runtime
This is one of the biggest advantages.

We can add a setter to Vehicle:
public void setDriveStrategy(DriveStrategy strategy) {
    this.driveStrategy = strategy;
}
Now:

Vehicle vehicle = new PassengerVehicle();

vehicle.drive(); 
// Normal driving

vehicle.setDriveStrategy(new SportsDriveStrategy());

vehicle.drive();
// Sports driving


## Advantages and interview takeaways
Concept	            Application
Composition	        Vehicle HAS-A DriveStrategy
Polymorphism	    Different strategies implement drive()
OCP	                Add new strategies without modifying existing ones
DIP	                Vehicle depends on the interface
Code reuse	        Multiple vehicles can reuse the same strategy
Runtime             flexibility	Change behaviour dynamically

#### Strategy Pattern is a behavioural design pattern that encapsulates interchangeable behaviours into separate classes and allows the client to select or change the behaviour without modifying the class that uses it.

## UML diagram
![alt text](image-1.png)