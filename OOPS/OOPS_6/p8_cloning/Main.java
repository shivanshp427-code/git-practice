package OOPS_6.p8_cloning;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Human shivansh = new Human(20, "shivansh");
      //   Human twin = new Human(shivansh);

        Human twin = (Human)shivansh.clone();
        System.out.println(twin.age + " " + twin.name);
        System.out.println(Arrays.toString(twin.arr));

        twin.arr[0] = 100;

        System.out.println(Arrays.toString(twin.arr));
    }
}
