import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public class AtomicsDemo {
    static int plainCounter = 0;
    static volatile int volatileCounter = 0;

    public static void main(String[] args) throws Exception {
        final int THREADS = 4, PER = 100_000;
        AtomicInteger atomic = new AtomicInteger();
        LongAdder adder = new LongAdder();
        Object lock = new Object();
        int[] syncCounter = {0};

        try (ExecutorService pool = Executors.newFixedThreadPool(THREADS)) {
            for (int t = 0; t < THREADS; t++) pool.submit(() -> {
                for (int i = 0; i < PER; i++) {
                    plainCounter++;                       // data race: read-modify-write is not atomic
                    volatileCounter++;                    // volatile gives visibility, NOT atomicity
                    atomic.incrementAndGet();             // atomic compare-and-set
                    adder.increment();                    // striped counters: best under heavy contention
                    synchronized (lock) { syncCounter[0]++; }
                }
            });
        }
        int expected = THREADS * PER;
        System.out.println("expected          " + expected);
        System.out.println("AtomicInteger     " + atomic.get() + " " + (atomic.get() == expected));
        System.out.println("LongAdder         " + adder.sum() + " " + (adder.sum() == expected));
        System.out.println("synchronized      " + syncCounter[0] + " " + (syncCounter[0] == expected));
        System.out.println("plain int exact?  " + (plainCounter == expected) + "   volatile int exact? " + (volatileCounter == expected) + "   (almost always false)");

        // compareAndSet is the building block
        AtomicInteger a = new AtomicInteger(5);
        System.out.println(a.compareAndSet(5, 6) + " " + a.compareAndSet(5, 7) + " " + a.get());
        System.out.println(a.updateAndGet(x -> x * 10) + " " + a.getAndAdd(1) + " " + a.get());

        // ConcurrentHashMap: atomic per-key operations; merge replaces get-then-put
        ConcurrentHashMap<String, Integer> counts = new ConcurrentHashMap<>();
        try (ExecutorService pool = Executors.newFixedThreadPool(THREADS)) {
            for (int t = 0; t < THREADS; t++) pool.submit(() -> { for (int i = 0; i < 10_000; i++) counts.merge("hits", 1, Integer::sum); });
        }
        System.out.println(counts);
    }
}
