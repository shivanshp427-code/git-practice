package OOPS_6.p2_shapeInterface;

// Define an interface named Shape
interface Shape2 {

    // Abstract method for calculating the area
    double calculateArea();
}

// Implement the interface
// in a class named Circle
class Circle2 implements Shape2 {

    private double r;

    // Constructor for Circle
    public Circle2(double r) {

        this.r = r;
    }

    // Implementing the abstract method
    // from the Shape interface
    public double calculateArea() {
        return Math.PI * r * r;
    }
}

// Implement the interface in a
// class named Rectangle
class Rectangle2 implements Shape2 {

    private double length;
    private double width;

    // Constructor for Rectangle
    public Rectangle2(double length, double width) {

        this.length = length;
        this.width = width;
    }

    // Implementing the abstract
    // method from the Shape interface
    public double calculateArea() {
        return length * width;
    }
}

class Main2 {
    public static void main(String[] args) {

        // Reference type is the interface (Shape)
        Shape2 cir = new Circle2(5.0);
        Shape2 rect = new Rectangle2(4.0, 6.0);

        // Dynamic method dispatch — decides which method to call at runtime
        System.out.println("Area of Circle: " + cir.calculateArea());
        System.out.println("Area of Rectangle: " + rect.calculateArea());
    }
}