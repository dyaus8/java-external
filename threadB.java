class Task implements Runnable {
    String taskName;

    Task(String name) { 
        this.taskName = name; 
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(taskName + " executing step " + i
                + " | Priority: " + Thread.currentThread().getPriority());
        }
    }
}

public class threadB {
    public static void main(String[] args) {
        Task   r1 = new Task("Downloader");
        Task   r2 = new Task("Renderer");

        Thread t1 = new Thread(r1, "Thread-1");
        Thread t2 = new Thread(r2, "Thread-2");

        t1.setPriority(3);
        t2.setPriority(8);

        t1.start();
        t2.start();
    }
}