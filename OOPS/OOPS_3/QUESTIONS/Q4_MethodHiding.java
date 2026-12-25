package OOPS_3.QUESTIONS;

// NO! static methods don't override, bas HIDE ho te hai(Method Hiding).
public class Q4_MethodHiding {

    static class Parent {
        static void hello() {
            System.out.println("Parent hello");
        }
    }
    static class Child extends Parent {
        static void hello() {
            System.out.println("Child hello");
        }
    }
    public static void main(String[] args) {
        Parent p = new Child();
        p.hello();
        Child.hello();
    }
}

