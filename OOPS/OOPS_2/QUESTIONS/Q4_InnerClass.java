package OOPS_2.QUESTIONS;

public class Q4_InnerClass {
    static class outer {
        private int x = 10;

        class inner {
            int get() {
                return x * 2;
            }
        }
    }

    public static void main(String[] args) {

        outer o = new outer();
        outer.inner in = o.new inner();
        System.out.println("Inner result = " + in.get());
    }
}
