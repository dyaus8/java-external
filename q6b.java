class StaticBlock{
    static int number;
    static{
        System.out.println("Static Block.");
        number = 100;
    }

    static void display(){
        System.out.println("Run This");
        System.out.println("Number: "+ number);
    }
}

public class q6b {
    public static void main(String[] args) {
        StaticBlock.display();
        System.out.println("Hi");
    }
}
