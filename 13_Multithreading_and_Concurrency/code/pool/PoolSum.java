import java.util.concurrent.*;

class Task implements Runnable {
    private final int[] array; private final int low, high; private volatile long sum;
    Task(int[] a, int l, int h) { array = a; low = l; high = h; }
    public void run() { long s = 0; for (int i = low; i < high; i++) s += array[i]; sum = s; }
    long get() { return sum; }
}

/** ExecutorService: submit tasks, not threads. */
public class PoolSum {
    public static void main(String[] args) throws Exception {
        int size = 1_000_000; int[] array = new int[size];
        for (int i = 0; i < size; i++) array[i] = i % 10;
        ExecutorService exec = Executors.newFixedThreadPool(2);                // a pool of 2 reusable threads
        Task left = new Task(array, 0, size / 2), right = new Task(array, size / 2, size);
        exec.execute(left); exec.execute(right);                               // the tasks wait in a queue for a free thread
        exec.shutdown();                                                        // no new tasks; finish the submitted ones
        exec.awaitTermination(5L, TimeUnit.SECONDS);                            // WAIT: otherwise the results may not be ready
        System.out.println("sum = " + (left.get() + right.get()));

        // 10 tasks on only 3 threads: names show that threads are REUSED
        ExecutorService three = Executors.newFixedThreadPool(3);
        java.util.Set<String> names = java.util.concurrent.ConcurrentHashMap.newKeySet();
        for (int i = 0; i < 10; i++) three.execute(() -> names.add(Thread.currentThread().getName()));
        three.shutdown(); three.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("10 tasks used " + names.size() + " threads (at most 3)");

        // callable + future: tasks that return a value
        ExecutorService one = Executors.newSingleThreadExecutor();
        Future<Integer> f = one.submit(() -> 6 * 7);
        System.out.println("future result: " + f.get());
        one.shutdown();
    }
}
