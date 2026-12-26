package OOPS_6.p3_vehicleAbstract;

abstract class Vehicle {

    // Abstract method
    abstract void start();
}

// Concrete class
class Car extends Vehicle {

    @Override
    void start() {
        System.out.println(
                "Car starts with a key or button.");
    }
}

class Main {

    public static void main(String[] args) {

        Vehicle vehicle = new Car();
        vehicle.start();
    }
}