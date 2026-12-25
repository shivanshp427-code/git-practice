package OOPS_2.QUESTIONS;

public class Q2_MethodChaining {
    static class Calc {
        int value;

        Calc add(int x) {
            value += x;

            return this;
        }
    }

    public static void main(String[] args) {

        Calc obj = new Calc().add(5).add(3);
        System.out.println("Value = " + obj.value);
    }
}
