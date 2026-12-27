package OOPS_6.p5_comparing;


import java.util.Arrays;
import java.util.Comparator;

public class main {
    public static void main(String[] args) {
        Student shivansh = new Student(12, 89.76f);
        Student vaishnavi = new Student(5, 99.52f);
        Student arpit = new Student(2, 95.52f);
        Student karan = new Student(13, 77.52f);
        Student sachin = new Student(9, 96.52f);

        Student[] list = {shivansh, vaishnavi, arpit, karan, sachin};

//        System.out.println(Arrays.toString(list));
//        Arrays.sort(list, new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                return -(int) (o1.marks - o2.marks);  // (+) for ascending sort. (-) for descending sort.
//
//            }
//        });

  //      Arrays.sort(list(o1, o2) -> -(int)(o1.marks - o2.marks));

        System.out.println(Arrays.toString(list));

//        if (shivansh.compareTo(vaishnavi) < 0) {
//            System.out.println(shivansh.compareTo(vaishnavi));
//            System.out.println("vaishnavi has more marks");
//        }
    }
}
