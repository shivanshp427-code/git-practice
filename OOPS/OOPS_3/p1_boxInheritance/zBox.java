package OOPS_3.p1_boxInheritance;
// box is parent class.
public class zBox {
    double l;
    double h;
    double w;

    zBox() {
        this.h = -1;
        this.l = -1;
        this.w = -1;
    }

    zBox(double side) {
      //  super();    object class.
        this.w = side;
        this.l = side;
        this.h = side;
    }

    zBox(double l, double h, double w) {
        this.l = l;
        this.h = h;
        this.w = w;
    }

    zBox(zBox old) {
        this.h = old.h;
        this.l = old.l;
        this.w = old.w;
    }

    public void information() {
        System.out.println("Running the box");
    }
}
