// COPY CONSTRUCTOR.

package OOPS_2.p1_constructors;

public class CopyConstructor {
    // data members of the class
    String name;
    int id;

    // Parameterized Constructor
    CopyConstructor(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Copy Constructor (takes an object of the same class)
    CopyConstructor(CopyConstructor obj2) {
        this.name = obj2.name;
        this.id = obj2.id;
    }

    public static void main(String[] args) {
        // This invokes the parameterized constructor
        System.out.println("First Object");
        CopyConstructor geek1 = new CopyConstructor("Sweta", 68);
        System.out.println("GeekName: " + geek1.name + " and GeekId: " + geek1.id);

        System.out.println();

        // This invokes the copy constructor
        CopyConstructor geek2 = new CopyConstructor(geek1);
        System.out.println("Copy Constructor used Second Object");
        System.out.println("GeekName: " + geek2.name + " and GeekId: " + geek2.id);
    }
}
