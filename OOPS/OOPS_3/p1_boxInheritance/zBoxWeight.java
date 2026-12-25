package OOPS_3.p1_boxInheritance;
// box weight is a children class.
// CW_4 represents BoxWeight which extends CW_2 (Box)
public class zBoxWeight extends zBox {
    double weight;

    public zBoxWeight() {
        this.weight = -1;
    }

    zBoxWeight(zBoxWeight other) {
        super(other);
        weight = other.weight;
    }

    zBoxWeight(double side, double weight) {
        super(side);
        this.weight = weight;
    }

    public zBoxWeight(double l, double h, double w, double weight) {
        // used to initiate values present in parent class.
        super(l, h, w); // Calls parent constructor box.
     //   System.out.println(super.w);

        this.weight = weight;
    }
}
