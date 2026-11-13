import java.util.*;
import java.util.concurrent.*;

/** BlockingQueue: the thread-safe hand-off between producers and consumers (no wait/notify by hand). */
public class ProducerConsumer {
    static final int POISON = -1;

    public static void main(String[] args) throws Exception {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(3);       // bounded: put() blocks when full
        List<Integer> consumed = Collections.synchronizedList(new ArrayList<>());

        Thread producer = new Thread(() -> {
            try { for (int i = 1; i <= 10; i++) queue.put(i); queue.put(POISON); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread consumer = new Thread(() -> {
            try { for (int v; (v = queue.take()) != POISON; ) consumed.add(v * v); }   // take() blocks when empty
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        producer.start(); consumer.start();
        producer.join(); consumer.join();
        System.out.println(consumed);

        // offer/poll with timeouts instead of blocking forever
        BlockingQueue<String> q = new LinkedBlockingQueue<>();
        System.out.println(q.poll(100, TimeUnit.MILLISECONDS));           // null: nothing arrived
        BlockingQueue<Integer> one = new ArrayBlockingQueue<>(1);
        System.out.println(one.offer(1) + " " + one.offer(2));              // true false: full, offer does not block
    }
}
