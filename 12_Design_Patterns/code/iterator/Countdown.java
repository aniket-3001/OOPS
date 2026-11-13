import java.util.Iterator;
import java.util.NoSuchElementException;

/** Iterator pattern: clients traverse any collection through the same interface, without knowing its representation. */
class NumberRange implements Iterable<Integer> {              // our own collection
    private final int low, high;
    NumberRange(int low, int high) { this.low = low; this.high = high; }
    @Override public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            private int next = low;                            // bookkeeping lives in the iterator
            @Override public boolean hasNext() { return next <= high; }
            @Override public Integer next() { if (!hasNext()) throw new NoSuchElementException(); return next++; }
        };
    }
}

public class Countdown {
    public static void main(String[] args) {
        for (int n : new NumberRange(1, 5)) System.out.print(n + " ");      // foreach works because NumberRange is Iterable
        System.out.println();
        java.util.List<String> list = java.util.List.of("a", "b");
        for (Iterator<String> it = list.iterator(); it.hasNext(); ) System.out.print(it.next() + " ");   // same code for any collection
        System.out.println();
    }
}
