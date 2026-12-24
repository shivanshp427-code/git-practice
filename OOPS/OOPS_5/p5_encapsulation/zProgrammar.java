package OOPS_5.p5_encapsulation;

class Programmer {

    private String name;

    // Getter method used to get the data
    public String getName() {
        return name;
    }

    // Setter method is used to set or modify the data
    public void setName(String name) {

        this.name = name;
    }
}

class zmain {

    public static void main(String[] args) {

        Programmer p = new Programmer();
        p.setName("Name");
        System.out.println("Name=> " + p.getName());
    }
}
