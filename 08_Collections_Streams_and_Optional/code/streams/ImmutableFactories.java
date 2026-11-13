import java.util.*;

public class ImmutableFactories {
    public static void main(String[] args) {
        // immutable collection factories: null-hostile and unmodifiable
        List<Integer> li = List.of(1, 2, 3);
        try { li.add(4); } catch (UnsupportedOperationException e) { System.out.println("List.of is immutable"); }
        try { List.of(1, null); } catch (NullPointerException e) { System.out.println("List.of rejects null"); }
        Map<String, Integer> m = Map.of("a", 1, "b", 2);
        System.out.println(new TreeMap<>(m) + " " + Set.of(1).contains(1));
        List<Integer> copy = new ArrayList<>(li); copy.add(4);
        System.out.println(List.copyOf(copy));

        // Map helpers
        Map<String, Integer> counts = new TreeMap<>();
        for (String w : "a b a c a b".split(" ")) counts.merge(w, 1, Integer::sum);
        System.out.println(counts + " " + counts.getOrDefault("z", 0));
        Map<Integer, List<String>> byLen = new TreeMap<>();
        for (String w : List.of("a", "bb", "c", "dd")) byLen.computeIfAbsent(w.length(), k -> new ArrayList<>()).add(w);
        System.out.println(byLen);
    }
}
