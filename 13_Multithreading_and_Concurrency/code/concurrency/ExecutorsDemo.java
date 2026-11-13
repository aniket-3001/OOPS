import java.util.*;
import java.util.concurrent.*;

public class ExecutorsDemo {
    static long slowSquare(int n) throws InterruptedException { Thread.sleep(50); return (long) n * n; }

    public static void main(String[] args) throws Exception {
        // ExecutorService is AutoCloseable since Java 19: close() waits for the submitted tasks to finish
        try (ExecutorService pool = Executors.newFixedThreadPool(4)) {
            List<Future<Long>> futures = new ArrayList<>();
            for (int i = 1; i <= 5; i++) { final int n = i; futures.add(pool.submit(() -> slowSquare(n))); }   // Callable
            long sum = 0;
            for (Future<Long> f : futures) sum += f.get();                                                       // blocks until done
            System.out.println("sum of squares = " + sum);                                                      // 55

            // invokeAll: submit a batch and wait for all
            List<Callable<String>> jobs = List.of(() -> "a", () -> "b", () -> "c");
            StringBuilder sb = new StringBuilder();
            for (Future<String> f : pool.invokeAll(jobs)) sb.append(f.get());
            System.out.println(sb);

            // an exception inside a task is delivered when you call get()
            Future<Integer> bad = pool.submit(() -> { if (true) throw new IllegalStateException("boom"); return 1; });
            try { bad.get(); }
            catch (ExecutionException e) { System.out.println("ExecutionException caused by " + e.getCause()); }

            // timeouts and cancellation
            Future<Long> slow = pool.submit(() -> { Thread.sleep(5000); return 1L; });
            try { slow.get(100, TimeUnit.MILLISECONDS); } catch (TimeoutException e) { System.out.println("timed out, cancelling: " + slow.cancel(true)); }
        }

        // the classic form: shutdown() then awaitTermination()
        ExecutorService p2 = Executors.newSingleThreadExecutor();
        p2.submit(() -> System.out.println("ran on a pool thread: " + Thread.currentThread().getName().startsWith("pool-")));
        p2.shutdown();
        System.out.println("terminated in time: " + p2.awaitTermination(2, TimeUnit.SECONDS));
    }
}
