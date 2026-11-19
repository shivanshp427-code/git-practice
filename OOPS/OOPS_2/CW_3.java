// PARAMETERISED CONSTRUCTOR.

package OOPS_2;

public class CW_3 {
    // data members of the class
    String name;
    int id;

    // Parameterized Constructor
    CW_3(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Method to display object data
    void display() {
        System.out.println("GeekName: " + name + " and GeekId: " + id);
    }

    public static void main(String[] args) {
        // This will invoke the parameterized constructor
        CW_3 geek1 = new CW_3("Sweta", 68);
        geek1.display();
    }
}
