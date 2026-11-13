/** Parallel array sum: Runnable and Thread versions, and the common mistakes. */
class RunnableSum implements Runnable {
    private final int[] array; private final int low, high; private long sum;
    RunnableSum(int[] arr, int l, int h) { array = arr; low = l; high = h; }
    @Override public void run() { for (int i = low; i < high; i++) sum += array[i]; }   // run() is void: results go into fields
    long getResult() { return sum; }
}

class ThreadSum extends Thread {
    private final int[] array; private final int low, high; private long sum;
    ThreadSum(int[] arr, int l, int h) { array = arr; low = l; high = h; }
    @Override public void run() { for (int i = low; i < high; i++) sum += array[i]; }
    long getResult() { return sum; }
}

public class ArraySums {
    public static void main(String[] args) throws InterruptedException {
        int size = 1_000_000;
        int[] array = new int[size];
        for (int i = 0; i < size; i++) array[i] = i % 10;                      // exact sum: 4_500_000

        // 1. two Runnable tasks on two threads
        RunnableSum left = new RunnableSum(array, 0, size / 2), right = new RunnableSum(array, size / 2, size);
        Thread t1 = new Thread(left), t2 = new Thread(right);
        t1.start(); t2.start();                                                // start BOTH first ...
        t1.join(); t2.join();                                                  // ... then wait for both (join throws InterruptedException)
        System.out.println("Runnable version: " + (left.getResult() + right.getResult()));

        // 2. subclassing Thread
        ThreadSum a = new ThreadSum(array, 0, size / 2), b = new ThreadSum(array, size / 2, size);
        a.start(); b.start(); a.join(); b.join();
        System.out.println("Thread version  : " + (a.getResult() + b.getResult()));

        // 3. mistake: start() immediately followed by join() makes the program sequential (two threads, no parallelism)
        RunnableSum x = new RunnableSum(array, 0, size / 2), y = new RunnableSum(array, size / 2, size);
        Thread tx = new Thread(x), ty = new Thread(y);
        tx.start(); tx.join(); ty.start(); ty.join();
        System.out.println("sequential by mistake: " + (x.getResult() + y.getResult()));

        // 4. mistake: calling run() directly does NOT create a thread
        Thread direct = new Thread(() -> System.out.println("run() directly executes on thread: " + Thread.currentThread().getName()));
        direct.run();                                                          // runs in "main"
        Thread started = new Thread(() -> System.out.println("start() executes on thread: " + Thread.currentThread().getName()), "worker-1");
        started.start(); started.join();

        // 5. a thread can be started only once
        Thread once = new Thread(() -> {});
        once.start(); once.join();
        try { once.start(); } catch (IllegalThreadStateException e) { System.out.println("IllegalThreadStateException: a thread cannot be restarted"); }

        // 6. states, priority, daemon
        Thread s = new Thread(() -> {});
        System.out.println(s.getState() + " " + s.getPriority() + " daemon=" + s.isDaemon());   // NEW 5 daemon=false
        s.start(); s.join();
        System.out.println(s.getState());                                       // TERMINATED
        System.out.println("main priority " + Thread.currentThread().getPriority() + ", MIN/NORM/MAX = " + Thread.MIN_PRIORITY + "/" + Thread.NORM_PRIORITY + "/" + Thread.MAX_PRIORITY);
    }
}
