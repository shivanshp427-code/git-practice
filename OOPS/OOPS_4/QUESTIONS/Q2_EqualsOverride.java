package OOPS_4.QUESTIONS;

public class Q2_EqualsOverride {

    static class Point {
        int x;
        int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Point)) {
                return false;

        }
            Point p = (Point) o;

            return this.x == p.x && this.y == p.y;

        }
    }

    public static void main(String[] args) {
        Point p1 = new Point(2, 3);
        Point p2 = new Point(2, 3);

        System.out.println("Equal: " + p1.equals(p2));
        System.out.println("Same reference: " + (p1 == p2));
    }
}
