package OOPS_5.QUESTIONS;

public class Q1_AbsClass {
    static abstract class Shape {
        abstract double area();

        String describe() {
            return "Shape with Area";
        }
    }

    static class Circle extends Shape {
        double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        double area() {
            return 3.14 * radius * radius;
        }

        @Override
        String describe() {

            return "Circle";
        }

        public static void main(String[] args) {
            Shape s = new Circle(2);

            System.out.println("Shape : " + s.describe());
            System.out.println("Area : " + s.area());
        }
    }
}