import java.util.*;

public class HashKeys {
    // 1. equals without hashCode: broken in hash-based collections
    static class P1 {
        final int x; P1(int x) { this.x = x; }
        @Override public boolean equals(Object o) { return o instanceof P1 p && p.x == x; }
    }
    // 2. both overridden: correct
    static class P2 {
        final int x; P2(int x) { this.x = x; }
        @Override public boolean equals(Object o) { return o instanceof P2 p && p.x == x; }
        @Override public int hashCode() { return Integer.hashCode(x); }
    }
    // 3. mutable key whose hashCode depends on mutable state
    static class P3 {
        int x; P3(int x) { this.x = x; }
        @Override public boolean equals(Object o) { return o instanceof P3 p && p.x == x; }
        @Override public int hashCode() { return Integer.hashCode(x); }
    }
    // 4. constant hashCode: still correct, but every key collides; count equals() calls
    static int equalsCalls = 0;
    static class P4 {
        final int x; P4(int x) { this.x = x; }
        @Override public boolean equals(Object o) { equalsCalls++; return o instanceof P4 p && p.x == x; }
        @Override public int hashCode() { return 42; }
    }
    record Pt(int x, int y) { }                          // records: equals/hashCode generated: safe keys

    public static void main(String[] args) {
        Set<P1> s1 = new HashSet<>(); s1.add(new P1(1));
        System.out.println("equals only:   contains(new P1(1)) = " + s1.contains(new P1(1)));
        Set<P2> s2 = new HashSet<>(); s2.add(new P2(1));
        System.out.println("equals+hash:   contains(new P2(1)) = " + s2.contains(new P2(1)));

        Map<P3, String> m3 = new HashMap<>(); P3 k = new P3(1); m3.put(k, "v");
        k.x = 2;                                         // mutate the key after insertion
        System.out.println("mutated key:   get(k) = " + m3.get(k) + ", get(new P3(1)) = " + m3.get(new P3(1)) + ", size = " + m3.size());

        Map<P4, Integer> m4 = new HashMap<>();
        for (int i = 0; i < 20; i++) m4.put(new P4(i), i);
        equalsCalls = 0; m4.get(new P4(19));
        System.out.println("constant hash: one lookup needed " + (equalsCalls > 1) + " equals() calls (many keys share one bucket)");

        Map<Pt, String> grid = new HashMap<>(); grid.put(new Pt(1, 2), "tree");
        System.out.println("record key:    " + grid.get(new Pt(1, 2)));

        // how the bucket index is chosen (HashMap, table length n is a power of two)
        int n = 16, h = "hello".hashCode();
        int spread = h ^ (h >>> 16);
        System.out.println("hash " + h + " spread " + spread + " index " + ((n - 1) & spread));

        // String and Integer keys are safe: immutable with good hashCode
        System.out.println("ab".hashCode() + " " + Objects.hash(1, 2) + " " + Arrays.hashCode(new int[]{1, 2}) + " " + List.of(1, 2).hashCode());
    }
}
