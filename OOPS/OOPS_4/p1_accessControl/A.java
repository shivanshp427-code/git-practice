package OOPS_4.p1_accessControl;

// 1. Class A (Access Modifiers Example)
public class A {
    private int num;
    String name;
    int[] arr;

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public A(int num, String name) {
        this.num = num;
        this.name = name;
        this.arr = new int[num];
    }
}

// 2. Singleton Class (Jiska sirf ek hi object ban sakta hai)
class Singleton {
    // Step a: private instance jo khud class ka reference hold karega
    private static Singleton instance;

    // Step b: private constructor taaki bahar se koi 'new Singleton()' na kar sake
    private Singleton() {

    }

    // Step c: public static method jo single object provide karega
    public static Singleton getInstance() {
        // check whether 1 obj only is created or not
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}

// 3. Main driver class
class main {
    public static void main(String[] args) {
        // --- Access Modifiers (Class A) Testing ---
        A a = new A(10, "Shivansh");
        System.out.println("Num via getter: " + a.getNum());
        
        // int n = a.num; // ❌ ERROR: 'num' has private access in 'OOPS_4.A'

        // --- Singleton Class Testing ---
        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();
        Singleton obj3 = Singleton.getInstance();

        // Teeno reference variables ek hi memory object ko point kar rahe hain:
        System.out.println("obj1 == obj2: " + (obj1 == obj2)); // true
        System.out.println("obj2 == obj3: " + (obj2 == obj3)); // true
    }
}
