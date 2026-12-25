package OOPS_3.p2_inheritance;

//Super class
class Vehicle {
    Vehicle() {
        System.out.println("This is a Vehicle");
    }
}

// Subclass
class Car extends Vehicle {
    Car() {
        System.out.println("This Vehicle is Car");
    }
}

class Test {
    public static void main(String[] args) {
        // Creating object of subclass invokes base class constructor
        Car2 obj = new Car2();
    }
}

