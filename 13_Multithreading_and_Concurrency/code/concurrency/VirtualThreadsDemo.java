import java.time.Duration;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/** Virtual threads (Java 21): cheap threads for blocking I/O style code. Requires Java 21+. */
public class VirtualThreadsDemo {
    public static void main(String[] args) throws Exception {
        AtomicInteger done = new AtomicInteger();
        long start = System.nanoTime();
        try (ExecutorService ex = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10_000; i++)
                ex.submit(() -> { Thread.sleep(Duration.ofMillis(200)); done.incrementAndGet(); return null; });   // blocking is cheap
        }                                                                                                        // close() waits
        long ms = (System.nanoTime() - start) / 1_000_000;
        System.out.println(done.get() + " tasks finished; much faster than 10000 x 200 ms sequentially: " + (ms < 5000));

        Thread v = Thread.ofVirtual().name("v-1").start(() -> System.out.println("virtual? " + Thread.currentThread().isVirtual()));
        v.join();
        Thread p = Thread.ofPlatform().name("p-1").start(() -> System.out.println("virtual? " + Thread.currentThread().isVirtual()));
        p.join();
    }
}
