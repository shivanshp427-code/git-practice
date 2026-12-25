package OOPS_3.p1_boxInheritance;

// Multilevel Inheritance: Box -> BoxWeight -> BoxPrice
public class zBoxPrice extends zBoxWeight {
    double cost;

    // Default Constructor
    public zBoxPrice() {
        super();
        this.cost = -1;
    }

    // Copy Constructor
    public zBoxPrice(zBoxPrice other) {
        super(other);
        this.cost = other.cost;
    }

    // Full Parameterized Constructor
    public zBoxPrice(double l, double h, double w, double weight, double cost) {
        super(l, h, w, weight); // Calls BoxWeight constructor
        this.cost = cost;
    }

    public zBoxPrice(double side, double weight, double cost) {
        super(side, weight);
        this.cost = cost;
    }
}
