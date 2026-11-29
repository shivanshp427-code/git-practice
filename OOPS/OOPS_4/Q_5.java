package OOPS_4;

public class Q_5 {

    static class Animal {

    }

    static class Dog extends Animal {

    }

    public static void main(String[] args) {
        Animal an = new Dog();

        System.out.println("Class: " + an.getClass().getSimpleName());
    }
}