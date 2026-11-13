import java.lang.management.ManagementFactory;
import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;

/** Two threads take two locks in opposite order. Then the fix: one global lock order. */
public class DeadlockDemo {
    static final ReentrantLock A = new ReentrantLock(), B = new ReentrantLock();

    static Thread worker(String name, ReentrantLock first, ReentrantLock second, CountDownLatch bothHoldFirst) {
        return new Thread(() -> {
            try {
                first.lockInterruptibly();
                try {
                    bothHoldFirst.countDown(); bothHoldFirst.await();          // make the bad interleaving certain
                    second.lockInterruptibly();                                // each waits for the lock the other holds
                    second.unlock();
                } finally { if (first.isHeldByCurrentThread()) first.unlock(); }
            } catch (InterruptedException e) { /* we interrupt the deadlocked threads below to end the demo */ }
        }, name);
    }

    public static void main(String[] args) throws Exception {
        CountDownLatch latch = new CountDownLatch(2);
        Thread t1 = worker("t1", A, B, latch), t2 = worker("t2", B, A, latch);     // opposite order
        t1.start(); t2.start();
        Thread.sleep(300);
        long[] ids = ManagementFactory.getThreadMXBean().findDeadlockedThreads();
        System.out.println("deadlocked threads detected: " + (ids == null ? 0 : ids.length));
        t1.interrupt(); t2.interrupt(); t1.join(); t2.join();

        // FIX: everybody acquires the locks in the same global order (A before B)
        CountDownLatch none = new CountDownLatch(0);
        Thread f1 = worker("f1", A, B, none), f2 = worker("f2", A, B, none);
        f1.start(); f2.start(); f1.join(2000); f2.join(2000);
        System.out.println("with consistent lock order both finished: " + (!f1.isAlive() && !f2.isAlive()));

        // another defence: tryLock with a timeout
        A.lock();
        Thread t = new Thread(() -> {
            try { System.out.println("tryLock got it? " + A.tryLock(100, TimeUnit.MILLISECONDS)); } catch (InterruptedException ignored) { }
        });
        t.start(); t.join(); A.unlock();
    }
}
