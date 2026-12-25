package OOPS_3.p3_polymorphism;

public class ObjectPrint {

    int num;

    public ObjectPrint(int num) {
        this.num = num;
    }

    @Override

    public String toString() {
        return "objectprint{" + "num=" + num + '}';
    }



    public static void main(String[] args) {
        ObjectPrint obj = new ObjectPrint(54);

        System.out.println(obj);
    }
}
