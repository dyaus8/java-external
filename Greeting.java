package mypack;              // must be FIRST statement

public class Greeting {
    public void sayHello(String name) {
        System.out.println("Hello, " + name + "! Welcome to mypack.");
    }

    public void showInfo() {
        System.out.println("Package: mypack | Class: Greeting");
    }
}
