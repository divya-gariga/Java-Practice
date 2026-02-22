package Inheritance;

 interface OperateCar {
    // ...
    default void startEngine(int key) {
        // Implementation
    }
}

 interface FlyCar {
    // ...
    default void startEngine(int key) {
        // Implementation
        System.out.println("key");
    }
}

public class FlyingCar implements OperateCar, FlyCar {
    // ...
    public void startEngine(int key) {
        FlyCar.super.startEngine(key);
        OperateCar.super.startEngine(key);
        FlyCar.super.startEngine(key);
    }
}
