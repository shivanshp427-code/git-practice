// CONSTRUCTOR OVERLOADING.

package OOPS_2.p1_constructors;

public class ConstructorOverloading {

    // constructor with one argument (String)
    ConstructorOverloading(String name) {
        System.out.println("Constructor with one argument - String: " + name);
    }

    // constructor with two arguments (String, int)
    ConstructorOverloading(String name, int age) {
        System.out.println("Constructor with two arguments - String and Integer: " + name + " " + age);
    }

    // Constructor with one argument of different type (long)
    ConstructorOverloading(long id) {
        System.out.println("Constructor with one argument - Long: " + id);
    }

    public static void main(String[] args) {
        // Creating objects of ConstructorOverloading by passing different arguments
        ConstructorOverloading geek2 = new ConstructorOverloading("Sweta");

        // Invoke the constructor with two arguments
        ConstructorOverloading geek3 = new ConstructorOverloading("Amiya", 28);

        // Invoke the constructor with one argument of type 'long'
        ConstructorOverloading geek4 = new ConstructorOverloading(325614567L);
    }
}