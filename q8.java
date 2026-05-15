class Calculator{
    int add(int a, int b){
        System.out.println("a + b = ");
        return a + b;
    }
    int add(int a, int b, int c){
        System.out.println("a + b + c = ");
        return a + b + c;
    }
    double add(double a, double b){
        System.out.println("a + b = ");
        return a + b;
    }
}

public class q8 {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(1.1, 1.7));
        System.out.println(c.add(2,1));
        System.out.println(c.add(11,13, 16));
    }
}
