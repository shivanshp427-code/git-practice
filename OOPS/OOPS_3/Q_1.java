package OOPS_3;

public class Q_1 {
    // Parent class
    static class Animal {
        void sound() {
            System.out.println("Animal sound");
        }
    }

    // Child class extending Animal
    static class Dog extends Animal {
        @Override
        void sound() {
            super.sound();
            System.out.println("Bark");
        }
    }

    public static void main(String[] args) {

        Dog dog = new Dog();
        dog.sound();
    }
}
