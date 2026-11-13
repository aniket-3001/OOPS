import java.util.HashMap;
import java.util.Map;

/** Flyweight: at most one instance for each distinct state. */
public class FlyweightPoint {
    private static final Map<String, FlyweightPoint> instances = new HashMap<>();
    private final int x, y;                                    // immutable: sharing is only safe for immutable objects
    private FlyweightPoint(int x, int y) { this.x = x; this.y = y; }

    public static FlyweightPoint getInstance(int x, int y) {
        String key = x + ", " + y;
        if (!instances.containsKey(key)) instances.put(key, new FlyweightPoint(x, y));   // (the slide wrote contains(key))
        return instances.get(key);
    }
    @Override public String toString() { return "(" + x + ", " + y + ")"; }

    public static void main(String[] args) {
        FlyweightPoint p1 = getInstance(1, 2), p2 = getInstance(1, 2), p3 = getInstance(3, 4);
        System.out.println((p1 == p2) + " " + (p1 == p3) + " " + instances.size() + " objects for 3 requests");
        String a = "neat", b = "neat", c = "n" + "eat", d = new String("neat");
        System.out.println("string pool: " + (a == b) + " " + (a == c) + " " + (a == d) + " " + (a == d.intern()));
    }
}
