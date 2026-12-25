package OOPS_5.QUESTIONS;

public class Q3_IntArray {
    interface Flyable {
        void Fly();
    }
    static class Bird implements Flyable {

        @Override
        public void Fly() {
            System.out.println("Bird flaps");
        }
    }

    static class Plane implements Flyable {
        @Override
        public void Fly() {
            System.out.println("Plane flies");
        }
    }

    public static void main(String[] args) {
        Flyable[] list = {new Bird(), new Plane() };
        for(Flyable f : list) {
            f.Fly();
        }
    }
}
