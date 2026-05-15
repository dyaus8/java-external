class Counter{
    static int count = 0;
    Counter() { count++; }

    static void showCount(){
        System.out.println("Objects Created: "+count);
    }
}

public class q6a {
    public static void main(String[] args) {
        new Counter();
        new Counter();
        new Counter();

        Counter.showCount();
    }
}
