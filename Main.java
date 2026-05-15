class MyThread extends Thread {
    MyThread(String name, int priority) {
        super(name);           // sets thread name via Thread constructor
        setPriority(priority);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " | Priority: "
                + getPriority() + " | Step: " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("LOW-Thread",  Thread.MIN_PRIORITY);  // 1
        MyThread t2 = new MyThread("MID-Thread",  Thread.NORM_PRIORITY); // 5
        MyThread t3 = new MyThread("HIGH-Thread", Thread.MAX_PRIORITY);  // 10

        t1.start();   // start() creates new call stack & calls run()
        t2.start();
        t3.start();
    }
    // Note: actual execution order depends on JVM scheduler
}