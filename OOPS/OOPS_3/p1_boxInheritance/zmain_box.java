package OOPS_3.p1_boxInheritance;

public class zmain_box {
    public static void main(String[] args) {
        // Base Box object using Box
//
//        Box box1 = new Box(4.6, 7.9, 9.9);
//        Box box2 = new Box(box1);
//
//        System.out.println("Box1 dimensions: " + box1.l + " " + box1.w + " " + box1.h);
//        System.out.println("Box2 copy dimensions: " + box2.l + " " + box2.w + " " + box2.h);
//
//        // Child BoxWeight object using BoxWeight (Inheritance demo)
//
//        BoxWeight box3 = new BoxWeight();
//        System.out.println("Default BoxWeight height: " + box3.h + ", weight: " + box3.weight);
//
//
//        BoxWeight box4 = new BoxWeight(2, 3, 4, 8);
//        System.out.println("Custom BoxWeight: l=" + box4.l + " h=" + box4.h + " w=" + box4.w + " weight=" + box4.weight);

//        Box box5 = new BoxWeight(2, 3, 4, 8);
//            System.out.println(box5.w);

        // there are many variables in both parents and child classes.
        // you are given access to variables that are in the ref type i.e. box weight.
        //hence, you should have access to weight variable.
        //this also means, that the ones you are trying to access should be initialised.
        //this is why error


        zBoxPrice box = new zBoxPrice(5, 8, 200);

    }

}
