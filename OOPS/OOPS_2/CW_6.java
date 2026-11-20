// CONSTRUCTOR OVERLOADING.

package OOPS_2;

public class CW_6 {

    // constructor with one argument (String)
    CW_6(String name) {
        System.out.println("Constructor with one argument - String: " + name);
    }

    // constructor with two arguments (String, int)
    CW_6(String name, int age) {
        System.out.println("Constructor with two arguments - String and Integer: " + name + " " + age);
    }

    // Constructor with one argument of different type (long)
    CW_6(long id) {
        System.out.println("Constructor with one argument - Long: " + id);
    }

    public static void main(String[] args) {
        // Creating objects of CW_6 by passing different arguments
        CW_6 geek2 = new CW_6("Sweta");

        // Invoke the constructor with two arguments
        CW_6 geek3 = new CW_6("Amiya", 28);

        // Invoke the constructor with one argument of type 'long'
        CW_6 geek4 = new CW_6(325614567L);
    }
}