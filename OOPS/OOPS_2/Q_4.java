package OOPS_2;

public class Q_4 {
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
