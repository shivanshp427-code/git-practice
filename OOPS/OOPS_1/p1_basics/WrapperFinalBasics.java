package OOPS_1.p1_basics;
public class WrapperFinalBasics {
        public static void main(String[] args) {
            // Concept 1: Primitives & Wrapper Class
            int a = 10;
            int b = 20;
            Integer num = 45; // Wrapper class (Object behind the scenes)

            // Concept 2: Swap fails because Java is Pass-by-Value
            swap(a, b);
            System.out.println("After swap: a = " + a + ", b = " + b); // Still 10, 20

            // Concept 3: final keyword with Primitives
            final int BONUS = 2;
            // BONUS = 3; // ERROR: Cannot assign a value to final variable

            // Concept 4: final keyword with Objects
            final A shivansh = new A("Shivansh patel");
            shivansh.name = "Other Name"; // ALLOWED: Object ka data change kar sakte hain!

            // shivansh = new A("New Object"); // ERROR: Reference re-assign nahi ho sakta!

            System.out.println("Name: " + shivansh.name);
        }

        // Java me pass by value hota hai, isliye primitive swap nahi hoga
        static void swap(int a, int b) {
            int temp = a;
            a = b;
            b = temp;
        }
    }

    class A {
        final int num = 10;
        String name;

        public A(String name) {
            this.name = name;
        }

        @Override
        protected void finalize() throws Throwable {
            System.out.println("Object is destroyed");
        }
    }
