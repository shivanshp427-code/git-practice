package OOPS_5.QUESTIONS;

public class Q5_MultiInheritance {
    interface A {
        void a();
    }
    interface B {
        void b();
    }

    static class C implements A, B {

        @Override
        public void a() {
            System.out.println("a called");
        }

        @Override
        public void b() {
            System.out.println("b called");
        }
    }

    public static void main(String[] args) {
        C obj = new C();
        obj.a();
        obj.b();
    }
}
