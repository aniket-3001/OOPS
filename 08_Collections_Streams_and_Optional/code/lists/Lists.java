import java.util.*;

public class Lists {
    public static void main(String[] args) {
        List<String> words = new ArrayList<String>();       // declare with the interface type
        words.add("this"); words.add("and"); words.add("that");
        System.out.println(words + " size=" + words.size() + " get(2)=" + words.get(2));
        List<String> words2 = new ArrayList<String>(words);  // copy constructor: copies the references
        words.add(1, "hi");                                  // insert at index 1, shifting the rest
        words.set(0, "THIS");                                // replace
        words.remove(2);                                     // remove by INDEX (here "and")
        System.out.println(words + " | copy unaffected: " + words2);
        try { words.get(10); } catch (IndexOutOfBoundsException e) { System.out.println("IndexOutOfBoundsException"); }

        // the bulk methods work on any Collection
        String[] array = {"red", "green", "blue", "ochre"};
        List<String> colors1 = Arrays.asList(array);          // fixed-size view of the array
        try { colors1.add("x"); } catch (UnsupportedOperationException e) { System.out.println("Arrays.asList: add() not supported"); }
        List<String> colors2 = new ArrayList<String>(colors1);
        colors2.add("purple");
        System.out.println(colors2 + " contains ochre=" + colors2.contains("ochre") + " indexOf(ochre)=" + colors2.indexOf("ochre"));
        colors2.remove("ochre");                              // remove by OBJECT: first match, O(n) search
        colors2.addAll(Arrays.asList("yellow", "pink", "purple"));
        colors2.removeAll(Arrays.asList("purple", "yellow"));
        System.out.println(colors2);
        List<String> front = colors2.subList(0, 3);           // a VIEW: changes write through
        front.remove("green"); front.add("orange");
        System.out.println(front + " -> underlying " + colors2);

        // boxing: List<int> is illegal; remove(int) vs remove(Object) trap
        List<Integer> nums = new ArrayList<>(List.of(10, 20, 30));
        nums.remove(1);                                       // INDEX 1 -> removes 20
        nums.remove(Integer.valueOf(10));                     // OBJECT 10
        System.out.println(nums);
        List<Integer> big = new ArrayList<>(List.of(126, 1000));
        System.out.println((big.get(1) == 1000) + " " + (big.get(1).intValue() == 1000));   // == with Integer and int unboxes: true
        Integer a = 1000, b = 1000, c = 100, d = 100;
        System.out.println((a == b) + " " + a.equals(b) + " " + (c == d));  // Integer cache: reference == is unreliable

        // ArrayList vs LinkedList API
        LinkedList<String> ll = new LinkedList<>(List.of("b", "c"));
        ll.addFirst("a"); ll.addLast("d");
        System.out.println(ll + " first=" + ll.getFirst() + " last=" + ll.getLast() + " removeFirst=" + ll.removeFirst());

        // sorting and utilities
        List<Integer> v = new ArrayList<>(List.of(5, 3, 9, 1));
        Collections.sort(v); System.out.println(v + " max=" + Collections.max(v));
        Collections.reverse(v); System.out.println(v);
    }
}
