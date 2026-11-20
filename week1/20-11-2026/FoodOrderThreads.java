// 20 Nov 2026 - Threads: creation, start, join, priority

class Kitchen extends Thread {
    Kitchen(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println(getName() + ": preparing food");
    }
}

public class FoodOrderThreads {

    public static void main(String[] args) throws InterruptedException {
        // Way 1: Runnable lambda
        Thread place = new Thread(() -> System.out.println("Placing order"), "Order-Thread");
        Thread confirm = new Thread(() -> System.out.println("Order confirmed"), "Confirm-Thread");

        // Way 2: extending Thread
        Kitchen kitchen = new Kitchen("Kitchen-Thread");

        place.setPriority(Thread.MAX_PRIORITY);
        confirm.setPriority(Thread.NORM_PRIORITY);
        kitchen.setPriority(Thread.MIN_PRIORITY);

        // Run in order using join()
        place.start();
        place.join();
        confirm.start();
        confirm.join();
        kitchen.start();
        kitchen.join();

        System.out.println("Order ready to pick up");

        System.out.println(place.getName() + " priority: " + place.getPriority());
        System.out.println(confirm.getName() + " priority: " + confirm.getPriority());
        System.out.println(kitchen.getName() + " priority: " + kitchen.getPriority());
        System.out.println("Main thread: " + Thread.currentThread().getName());
    }
}
