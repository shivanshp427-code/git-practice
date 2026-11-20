// COPY CONSTRUCTOR.

package OOPS_2;

public class CW_4 {
    // data members of the class
    String name;
    int id;

    // Parameterized Constructor
    CW_4(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Copy Constructor (takes an object of the same class)
    CW_4(CW_4 obj2) {
        this.name = obj2.name;
        this.id = obj2.id;
    }

    public static void main(String[] args) {
        // This invokes the parameterized constructor
        System.out.println("First Object");
        CW_4 geek1 = new CW_4("Sweta", 68);
        System.out.println("GeekName: " + geek1.name + " and GeekId: " + geek1.id);

        System.out.println();

        // This invokes the copy constructor
        CW_4 geek2 = new CW_4(geek1);
        System.out.println("Copy Constructor used Second Object");
        System.out.println("GeekName: " + geek2.name + " and GeekId: " + geek2.id);
    }
}
