import java.util.*;

public class Iterators {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(List.of("this", "and", "that"));

        // foreach is built on Iterator, but modifying the list inside it is an error
        try { for (String w : words) if (w.equals("this")) words.remove(w); }          // structural change while iterating
        catch (ConcurrentModificationException e) { System.out.println("ConcurrentModificationException in foreach"); }
        List<String> trap = new ArrayList<>(List.of("this", "and", "that"));
        for (String w : trap) if (w.equals("and")) trap.remove(w);                      // removing the second-to-last element: NO exception,
        System.out.println("no exception, but 'that' was silently skipped: " + trap);    // the loop just ends early (hasNext() sees size 2)

        words = new ArrayList<>(List.of("this", "and", "that"));
        Iterator<String> it = words.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (s.length() >= 4) it.remove();                 // the ONE allowed way to remove during iteration
        }
        System.out.println(words);                            // [and]

        // ListIterator: both directions, add, set
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3));
        ListIterator<Integer> li = list.listIterator();
        while (li.hasNext()) { int x = li.next(); if (x == 2) li.add(99); }   // insert after the current element
        System.out.print("forward: " + list + "  backward: ");
        while (li.hasPrevious()) System.out.print(li.previous() + " ");
        System.out.println();

        // any Iterable can be the target of foreach
        Iterable<Integer> countdown = () -> new Iterator<Integer>() {
            int n = 3;
            public boolean hasNext() { return n > 0; }
            public Integer next() { return n--; }
        };
        for (int n : countdown) System.out.print(n + " ");
        System.out.println();
    }
}
