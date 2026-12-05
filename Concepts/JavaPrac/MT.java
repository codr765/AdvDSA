public class MT {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println(i);
            }
        });

        t1.start();

        t1.join();

        System.out.println("Main finished");
    }
}

// State Meaning
// NEW Thread object created, but not started
// RUNNABLE Thread is ready or executing
// BLOCKED Waiting to acquire a lock
// WAITING Waiting indefinitely for another thread's action
// TIMED_WAITING Waiting for a specified amount of time
// TERMINATED Thread has completed execution