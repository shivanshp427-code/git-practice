package OOPS_3.QUESTIONS;

public class Q2_MethodOverloading {

    static class calc {

        int add(int a, int b) {
            return a + b;
        }

        double add(double a, double b) {
            return a + b;
        }
    }

    public static void main(String[] args) {
        calc calc = new calc();

        System.out.println(calc.add(2, 3));
        System.out.println(calc.add(2.5, 1.5));
    }
}
