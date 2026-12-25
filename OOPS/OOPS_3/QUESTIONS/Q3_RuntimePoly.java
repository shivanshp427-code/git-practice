package OOPS_3.QUESTIONS;

public class Q3_RuntimePoly {
    static class Shape {

        Double area() {
            return 0.0;
        }
    }

    static class Circle extends Shape {
        double r = 2;

        Double area() {
            return 3.14 * r * r;
        }
    }


    public static void main(String[] args) {
        Shape s = new Circle();
        System.out.println("Area = " + s.area());
    }
}
