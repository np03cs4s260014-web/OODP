package Week2WS;

class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car started");
    }
}

public class Single {
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.start();
    }
}