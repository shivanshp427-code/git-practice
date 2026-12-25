package OOPS_3.p2_inheritance;

// Base (Parent) Class
public class Vehicle3 {
    Vehicle3() {
        System.out.println("This is a Vehicle");
    }
}

// Child 1: Car3 inherits Vehicle3
class Car3 extends Vehicle3 {
    Car3() {
        System.out.println("This Vehicle is Car");
    }
}

// Child 2: Bus3 inherits Vehicle3 (Hierarchical Inheritance)
class Bus3 extends Vehicle3 {
    Bus3() {
        System.out.println("This Vehicle is Bus");
    }
}

// Main Test Class
class Test3 {
    public static void main(String[] args) {
        Car3 obj1 = new Car3();
        Bus3 obj2 = new Bus3();
    }
}
