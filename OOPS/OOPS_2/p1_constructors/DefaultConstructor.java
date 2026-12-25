// DEFAULT CONSTRUCTOR.

package OOPS_2.p1_constructors;

public class DefaultConstructor {
    String name;
    int age;

    public static void main(String[] args) {
        DefaultConstructor s = new DefaultConstructor();

        System.out.println(s.name); // null
        System.out.println(s.age);  // 0
    }
}
