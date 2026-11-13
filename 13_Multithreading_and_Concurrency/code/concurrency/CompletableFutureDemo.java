import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class CompletableFutureDemo {
    static CompletableFuture<Integer> price(String item) {
        return CompletableFuture.supplyAsync(() -> { sleep(50); return item.length() * 10; });
    }
    static void sleep(long ms) { try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } }

    public static void main(String[] args) throws Exception {
        // a pipeline of async steps
        CompletableFuture<String> f = CompletableFuture.supplyAsync(() -> 21)
            .thenApply(x -> x * 2)                       // transform (like map)
            .thenApply(x -> "answer=" + x);
        System.out.println(f.get());

        // combine two independent async results
        CompletableFuture<Integer> total = price("book").thenCombine(price("pencil"), Integer::sum);
        System.out.println("total " + total.join());      // 40 + 60 = 100

        // thenCompose: the next step is itself async (like flatMap)
        CompletableFuture<Integer> chained = price("pen").thenCompose(p -> price("x".repeat(p / 10)));
        System.out.println("chained " + chained.join());   // pen=30 -> "xxx"=30

        // fan-out / fan-in: allOf
        List<String> items = List.of("a", "bb", "ccc", "dddd");
        List<CompletableFuture<Integer>> all = items.stream().map(CompletableFutureDemo::price).toList();
        CompletableFuture.allOf(all.toArray(new CompletableFuture[0])).join();
        System.out.println(all.stream().map(CompletableFuture::join).collect(Collectors.toList()));

        // error handling
        CompletableFuture<Integer> failing = CompletableFuture.supplyAsync(() -> { if (true) throw new IllegalArgumentException("bad input"); return 1; });
        System.out.println(failing.exceptionally(ex -> -1).join());
        System.out.println(failing.handle((v, ex) -> ex == null ? "ok" : "failed: " + ex.getCause().getMessage()).join());
        try { failing.join(); } catch (CompletionException e) { System.out.println("join threw CompletionException wrapping " + e.getCause().getClass().getSimpleName()); }

        // timeout (Java 9+)
        CompletableFuture<Integer> slow = CompletableFuture.supplyAsync(() -> { sleep(2000); return 1; }).completeOnTimeout(-99, 100, TimeUnit.MILLISECONDS);
        System.out.println("timeout default " + slow.join());

        // your own executor instead of the shared ForkJoinPool.commonPool()
        try (ExecutorService io = Executors.newFixedThreadPool(2)) {
            System.out.println(CompletableFuture.supplyAsync(() -> Thread.currentThread().getName().startsWith("pool-"), io).join());
        }
    }
}
