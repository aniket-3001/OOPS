import java.util.concurrent.*;

/** Recursive divide and conquer with the fork/join framework. */
class FibAction extends RecursiveAction {                      // a task that returns no value: the result goes in a field
    final int n; int result;
    FibAction(int n) { this.n = n; }
    @Override protected void compute() {
        if (n < 2) { result = n; return; }
        FibAction left = new FibAction(n - 1), right = new FibAction(n - 2);
        left.fork();                                            // add to the pool (like execute); does not start a new thread
        right.compute();                                        // reuse the current thread for the other half
        left.join();                                            // wait for the forked task
        result = left.result + right.result;
    }
}
class FibTask extends RecursiveTask<Integer> {                  // a task that returns a value
    final int n; FibTask(int n) { this.n = n; }
    @Override protected Integer compute() {
        if (n < 2) return n;
        FibTask left = new FibTask(n - 1), right = new FibTask(n - 2);
        left.fork();
        return right.compute() + left.join();
    }
}
class FibThreshold extends RecursiveTask<Integer> {             // stop creating tasks below a cut-off
    static final int THRESHOLD = 10; final int n;
    FibThreshold(int n) { this.n = n; }
    private static int sequential(int n) { return n < 2 ? n : sequential(n - 1) + sequential(n - 2); }
    @Override protected Integer compute() {
        if (n < THRESHOLD) return sequential(n);
        FibThreshold left = new FibThreshold(n - 1), right = new FibThreshold(n - 2);
        left.fork();
        return right.compute() + left.join();
    }
}

public class Fib {
    static long time(Runnable r) { long t = System.nanoTime(); r.run(); return (System.nanoTime() - t) / 1_000_000; }
    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool(2);
        FibAction a = new FibAction(30); pool.invoke(a);
        System.out.println("RecursiveAction fib(30) = " + a.result);
        System.out.println("RecursiveTask   fib(30) = " + pool.invoke(new FibTask(30)));
        System.out.println("with threshold  fib(30) = " + pool.invoke(new FibThreshold(30)));
        long tNo = time(() -> pool.invoke(new FibTask(32))), tTh = time(() -> pool.invoke(new FibThreshold(32)));
        System.out.println("too many tiny tasks are slower: " + (tNo > tTh) + "  (no threshold " + tNo + " ms, threshold " + tTh + " ms)");
        pool.shutdown();
    }
}
