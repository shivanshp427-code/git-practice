package OOPS_3.p3_polymorphism;

class Circle extends Shapes {

    // this will run when obj of Circle is created.
    // hence it is overriding the parent method.
    @Override
    // this is called annotation.
    void area() {
        System.out.println("Area is pie * r * r");
    }

}


class Triangle extends Shapes {
    void area() {
        System.out.println("area is 0.5 * h * b");
    }

}


class Square extends Shapes {
    void area() {
        System.out.println("Area is Square of side");
    }

}

public class Shapes {
    void area() {
        System.out.println("I'm in shapes");
    }
// E arly binding.

    public static void main(String[] args) {
        Shapes shape = new Shapes();
        Circle circle = new Circle();
        Square square = new Square();

        square.area();

    }
}
