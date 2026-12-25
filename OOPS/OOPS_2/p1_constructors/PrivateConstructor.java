// PRIVATE CONSTRUCTOR.

package OOPS_2.p1_constructors;

public class PrivateConstructor {

    // Private constructor: prevents instantiation from outside
    private PrivateConstructor() {
        System.out.println("Private constructor called");
    }

    // Static method: can be accessed without creating an object
    public static void displayMessage() {
        System.out.println("Hello from PrivateConstructor class!");
    }

    public static void main(String[] args) {
        // PrivateConstructor u = new PrivateConstructor(); // Allowed inside the same class, but outside it would be an ERROR!
        PrivateConstructor.displayMessage();
    }
}
