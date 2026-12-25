package OOPS_5.QUESTIONS;

public class Q2_AbsConstructor {
    static abstract class Vehicle {
        String name;

        Vehicle(String name) {
            this.name = name;
        }

        abstract int Wheels();
    }

    static class Car extends Vehicle {
        Car() {
            super("car");
        }

        @Override
        int Wheels() {
            return 4;

        }
    }

    public static void main(String[] args) {
        Car c = new Car();
        System.out.println("Vehicle: " + c.name + ", Wheels: " + c.Wheels());
    }

}
