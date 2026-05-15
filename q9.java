class Animal{
    void sound(){
        System.out.println("Animal Makes a Generic sound.");
    }
    void breath(){
        System.out.println("Animal Breathes.");
    }
}

class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog Barks");
    }
}

class Cat extends Animal{
    @Override
    void sound(){
        super.sound();
        System.out.println("Cat Meows");
    }
}

public class q9 {
    public static void main(String[] args) {
        Animal a = new Animal();
        Animal b = new Dog();
        Animal c = new Cat();
        
        a.sound();
        b.breath();
        b.sound();
        c.sound();
    }
}
