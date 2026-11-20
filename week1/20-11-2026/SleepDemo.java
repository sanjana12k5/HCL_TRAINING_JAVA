// 20 Nov 2026 - Sequential vs concurrent execution with Thread.sleep

public class SleepDemo {

    static void task(String name) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(name + " done by " + Thread.currentThread().getName());
    }

    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();
        task("Task1");
        task("Task2");
        task("Task3");
        System.out.println("Sequential time: " + (System.currentTimeMillis() - start) + " ms");

        start = System.currentTimeMillis();
        Thread t1 = new Thread(() -> task("Task1"));
        Thread t2 = new Thread(() -> task("Task2"));
        Thread t3 = new Thread(() -> task("Task3"));
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        System.out.println("Concurrent time: " + (System.currentTimeMillis() - start) + " ms");
    }
}
