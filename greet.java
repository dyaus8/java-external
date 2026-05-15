import mypack.Greeting;      // importing our user-defined package

public class greet {
    public static void main(String[] args) {
        Greeting g = new Greeting();
        g.sayHello("Aditya");
        g.showInfo();
    }
}