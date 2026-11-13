import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

public class TopWords {
    public static void main(String[] args) {
        String text = "the cat and the dog and the bird";
        List<String> top2 = Arrays.stream(text.split(" "))
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
            .limit(2)
            .map(e -> e.getKey() + "=" + e.getValue())
            .toList();
        System.out.println(top2);

        // toList() returns an unmodifiable list, Collectors.toList() does not promise either
        try { Stream.of(1).toList().add(2); } catch (UnsupportedOperationException e) { System.out.println("Stream.toList() is unmodifiable"); }
        // parallel streams: only worth it for big, CPU-bound, stateless work
        System.out.println(IntStream.rangeClosed(1, 1_000_000).parallel().asLongStream().sum());
    }
}
