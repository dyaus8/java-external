abstract class Vehicle {
    String brand;
    
    Vehicle(String brand){
        this.brand = brand;
    }

    abstract void start();

    void displayBrand(){
        System.out.println("Brand: " + brand);
    }
}

class Car extends Vehicle{
    Car(String brand){
        super(brand);
    }

    @Override
    void start(){
        System.out.println("Starts with a Key.");
    }
}
class Bike extends Vehicle{
    Bike(String brand){
        super(brand);
    }

    @Override
    void start(){
        System.out.println("Starts with a kick.");
    }
}

public class abstractt {
    public static void main(String[] args){
        Vehicle v1 = new Bike("Hero");
        Vehicle v2 = new Car("Toyota");

        v1.start();
        v1.displayBrand();
        v2.start();
        v2.displayBrand();
    }
}
