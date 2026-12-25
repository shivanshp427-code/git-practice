package OOPS_3.p2_inheritance;


class Vehicle2 {
    Vehicle2() {
        System.out.println("This is a Vehicle");
    }
}

class FourWheeler2 extends Vehicle2 {
    FourWheeler2() {
        System.out.println("4 Wheeler Vehicles");
    }
}

class Car2 extends FourWheeler2 {
    Car2() {
        System.out.println("This 4 Wheeler Vehicle is a Car");
    }
}

class Test2 {
    public static void main(String[] args) {
        Car2 obj = new Car2(); // Triggers all constructors in order
    }
}

