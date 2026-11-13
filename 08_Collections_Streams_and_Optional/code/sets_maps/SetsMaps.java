import java.util.*;

public class SetsMaps {
    static class Book implements Comparable<Book> {
        private final String name; private final int pages;
        Book(int p, String s) { pages = p; name = s; }
        @Override public int compareTo(Book b) { return Integer.compare(pages, b.pages); }   // TreeSet uses this for ordering AND equality
        @Override public String toString() { return "Book name: " + name + "; pages = " + pages; }
    }

    public static void main(String[] args) {
        Set<Integer> nums = new HashSet<Integer>();
        for (int i = 1; i <= 10; i++) nums.add(i);
        for (int i = 1; i <= 5; i++) nums.add(i * i);         // only 16 and 25 are new
        System.out.println(nums.size() + " " + nums.add(4) + " " + nums.contains(9) + " " + nums.containsAll(Arrays.asList(1, 2, 3)));
        Set<Integer> x = new TreeSet<>(Arrays.asList(1, 2, 3, 4)), y = new TreeSet<>(Arrays.asList(3, 4, 5));
        Set<Integer> union = new TreeSet<>(x); union.addAll(y);
        Set<Integer> inter = new TreeSet<>(x); inter.retainAll(y);
        System.out.println("union " + union + " intersection " + inter + " x subset of union: " + union.containsAll(x));

        Set<String> hs = new HashSet<>(List.of("pear", "apple", "fig"));
        Set<String> ts = new TreeSet<>(hs);
        System.out.println("TreeSet (sorted): " + ts);

        Set<Book> set = new TreeSet<Book>();
        set.add(new Book(200, "DEF")); set.add(new Book(100, "ABC")); set.add(new Book(100, "XYZ"));   // same pages: "equal" for TreeSet
        for (Book b : set) System.out.println(b);

        Map<String, String> states = new HashMap<>();
        states.put("ca", "California"); states.put("az", "Arizona"); states.put("mn", "Minnesota"); states.put("nj", "New Jersey");
        System.out.println(states.get("ca") + " " + states.get("zz") + " " + states.containsKey("az"));
        states.put("ca", "The Golden State");                   // same key: the value is overwritten
        Map<String, String> sorted = new TreeMap<>(states);
        for (Map.Entry<String, String> e : sorted.entrySet()) System.out.println(e.getKey() + "->" + e.getValue());
        states.keySet().remove("az");                           // removing from the key set removes the entry
        System.out.println(states.size() + " " + states.values().contains("Minnesota"));

        Map<Integer, Book> map = new HashMap<Integer, Book>();
        map.put(Integer.valueOf(1), new Book(100, "ABC")); map.put(Integer.valueOf(2), new Book(200, "DEF"));
        for (Map.Entry<Integer, Book> e : map.entrySet()) System.out.println(e.getKey() + " : " + e.getValue());
        Map<String, List<Integer>> multi = new HashMap<>();
        multi.computeIfAbsent("1-5", k -> new ArrayList<>()).addAll(Arrays.asList(1, 2, 3, 4, 5));
        System.out.println(multi);
    }
}
