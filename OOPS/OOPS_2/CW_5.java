// PRIVATE CONSTRUCTOR.

package OOPS_2;

public class CW_5 {

    // Private constructor: prevents instantiation from outside
    private CW_5() {
        System.out.println("Private constructor called");
    }

    // Static method: can be accessed without creating an object
    public static void displayMessage() {
        System.out.println("Hello from CW_5 class!");
    }

    public static void main(String[] args) {
        // CW_5 u = new CW_5(); // Allowed inside the same class, but outside it would be an ERROR!
        CW_5.displayMessage();
    }
}
