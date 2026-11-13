import java.util.*;

public class Pitfalls {
    public static void main(String[] args) {
        // Arrays.asList: fixed-size, write-through view of the array
        String[] arr = {"a", "b", "c"};
        List<String> view = Arrays.asList(arr);
        view.set(0, "z");
        System.out.println(Arrays.toString(arr));                           // [z, b, c]: array changed
        try { view.add("d"); } catch (UnsupportedOperationException e) { System.out.println("Arrays.asList: add -> UnsupportedOperationException"); }

        // unmodifiable VIEW versus immutable COPY
        List<Integer> src = new ArrayList<>(List.of(1, 2, 3));
        List<Integer> viewU = Collections.unmodifiableList(src);
        List<Integer> copy = List.copyOf(src);
        src.add(4);
        System.out.println(viewU + " " + copy);                             // view sees 4, copy does not

        // subList is a view too
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        nums.subList(1, 3).clear();
        System.out.println(nums);                                           // [1, 4, 5]

        // remove(int) versus remove(Object)
        List<Integer> l = new ArrayList<>(List.of(10, 20, 30));
        l.remove(1);                       // index 1
        l.remove(Integer.valueOf(10));     // value 10
        System.out.println(l);                                              // [30]

        // modifying while iterating: ConcurrentModificationException; use removeIf or an Iterator
        List<Integer> xs = new ArrayList<>(List.of(1, 2, 3, 4));
        try { for (Integer x : xs) if (x == 2) xs.remove(x); } catch (ConcurrentModificationException e) { System.out.println("ConcurrentModificationException"); }
        xs = new ArrayList<>(List.of(1, 2, 3, 4)); xs.removeIf(x -> x % 2 == 0); System.out.println(xs);

        // Comparator by subtraction overflows
        Integer a = Integer.MIN_VALUE, b = 1;
        System.out.println("subtraction says " + (a - b) + " (positive => a > b?)  compare says " + Integer.compare(a, b));

        // Integer cache and == on boxed values
        Integer i1 = 127, i2 = 127, j1 = 128, j2 = 128;
        System.out.println((i1 == i2) + " " + (j1 == j2) + " " + j1.equals(j2));

        // sort stability: equal keys keep their original order
        List<String> words = new ArrayList<>(List.of("bb", "a", "cc", "d"));
        words.sort(Comparator.comparingInt(String::length));
        System.out.println(words);

        // HashSet of mutable lists is a trap; use immutable keys
        Map<List<Integer>, String> m = new HashMap<>(); List<Integer> key = new ArrayList<>(List.of(1)); m.put(key, "x"); key.add(2);
        System.out.println(m.get(key) + " " + m.containsKey(List.of(1)));

        // computeIfAbsent for grouping
        Map<Integer, List<String>> byLen = new TreeMap<>();
        for (String w : List.of("a", "bb", "c", "dd")) byLen.computeIfAbsent(w.length(), k -> new ArrayList<>()).add(w);
        System.out.println(byLen);
    }
}
