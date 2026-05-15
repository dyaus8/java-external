class Car{
    String name = "Toyota";
    int age = 1;

    void show(){
        System.out.println("Car is: "+name+" Its age is: "+age);
    }
}

class Door extends Car{
    int doors = 4;

    void display(){
        show();
        System.out.println("It has "+doors+" doors.");
    }
}

public class inheritance {
    public static void main(String[] args) {
        Door c1 = new Door();
        c1.display();
    }
}
