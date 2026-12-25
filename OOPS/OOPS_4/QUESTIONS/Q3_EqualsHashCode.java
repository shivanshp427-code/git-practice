package OOPS_4.QUESTIONS;

import java.util.HashSet;
import java.util.Objects;

public class Q3_EqualsHashCode {

    static class Point {
        int x;
        int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Point))
                return false;
            Point p = (Point) o;
            return this.x == p.x && this.y == p.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    public static void main(String[] args) {
        HashSet<Point> set = new HashSet<>();
        set.add(new Point(2, 3));
        set.add(new Point(2, 3));

        System.out.println("Set size = " + set.size());
    }
}
