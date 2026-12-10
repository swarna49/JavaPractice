package constructorsproblems;

public class ConstructorChaining {
	int carno;
    String carname;
    String color;
    int price;

    ConstructorChaining() {
        this(101);
        System.out.println("no-arg constructor called");
    }

    ConstructorChaining(int carno) {
        this(carno, "Honda");
        System.out.println("this in one arg constructor");
    }

    ConstructorChaining(int carno, String carname) {
        this(carno, carname, "white");
        System.out.println("this in two arg constructor");
    }

    ConstructorChaining(int carno, String carname, String color) {
        this(carno, carname, color, 10000);
        System.out.println("this in three arg constructor");
    }

    ConstructorChaining(int carno, String carname, String color, int price) {

        this.carno = carno;
        this.carname = carname;
        this.color = color;
        this.price = price;

        System.out.println("this in four arg constructor");
    }

    public static void main(String[] args) {
    	ConstructorChaining c1 = new ConstructorChaining();

        ConstructorChaining c2 = new ConstructorChaining(102,"Honda");
        ConstructorChaining c3 = new ConstructorChaining(103,"benz","white");
        ConstructorChaining c4 = new ConstructorChaining(104,"suziki","ounk",10000);
        
        System.out.println("\n--- Car 1 Details ---");
        System.out.println(c1.carno);
        System.out.println(c1.carname);
        System.out.println(c1.color);
        System.out.println(c1.price);

        System.out.println("\n--- Car 2 Details ---");
        System.out.println(c2.carno);
        System.out.println(c2.carname);
        System.out.println(c2.color);
        System.out.println(c2.price);

        System.out.println("\n--- Car 3 Details ---");
        System.out.println(c3.carno);
        System.out.println(c3.carname);
        System.out.println(c3.color);
        System.out.println(c3.price);

        System.out.println("\n--- Car 4 Details ---");
        System.out.println(c4.carno);
        System.out.println(c4.carname);
        System.out.println(c4.color);
        System.out.println(c4.price);
        
        
        
    }

}
