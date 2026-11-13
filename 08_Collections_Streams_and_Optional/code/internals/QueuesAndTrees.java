import java.util.*;
import java.util.stream.*;

public class QueuesAndTrees {
    public static void main(String[] args) {
        // PriorityQueue is a binary min-heap: peek/poll smallest, offer O(log n)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(List.of(5, 1, 4, 2, 3));
        System.out.println(minHeap.peek() + " " + minHeap.poll() + " " + minHeap.poll());
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder()); maxHeap.addAll(List.of(5, 1, 4)); System.out.println(maxHeap.poll());

        // top-k with a size-k min-heap: O(n log k)
        int[] nums = {7, 2, 9, 4, 9, 1, 8}; int k = 3;
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int v : nums) { heap.offer(v); if (heap.size() > k) heap.poll(); }
        List<Integer> top = new ArrayList<>(heap); top.sort(Comparator.reverseOrder());
        System.out.println("top " + k + " = " + top);

        // iterating a PriorityQueue is NOT sorted order
        System.out.println("poll order " + Stream.generate(minHeap::poll).limit(3).toList());

        // ArrayDeque: use it as a stack and as a queue (not Stack, not LinkedList)
        Deque<Integer> stack = new ArrayDeque<>(); stack.push(1); stack.push(2); stack.push(3);
        System.out.println(stack.pop() + " " + stack.peek() + " " + stack);
        Deque<Integer> queue = new ArrayDeque<>(); queue.offer(1); queue.offer(2); queue.offer(3);
        System.out.println(queue.poll() + " " + queue);
        try { new ArrayDeque<Integer>().addFirst(null); } catch (NullPointerException e) { System.out.println("ArrayDeque rejects null"); }

        // valid parentheses with a stack
        System.out.println(balanced("{[()]}") + " " + balanced("{[(])}"));

        // TreeMap: sorted keys, O(log n), navigation methods
        TreeMap<Integer, String> t = new TreeMap<>(Map.of(10, "a", 20, "b", 30, "c", 40, "d"));
        System.out.println(t.floorKey(25) + " " + t.ceilingKey(25) + " " + t.lowerKey(10) + " " + t.firstKey() + " " + t.headMap(30) + " " + t.tailMap(30, false) + " " + t.descendingMap());
        TreeSet<String> ts = new TreeSet<>(List.of("pear", "apple", "fig")); System.out.println(ts + " " + ts.first() + " " + ts.higher("fig"));

        // LinkedHashMap keeps insertion order, HashMap does not promise anything
        Map<String, Integer> lhm = new LinkedHashMap<>(); lhm.put("z", 1); lhm.put("a", 2); lhm.put("m", 3); System.out.println(lhm);
    }

    static boolean balanced(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(', '[', '{' -> st.push(c);
                case ')' -> { if (st.isEmpty() || st.pop() != '(') return false; }
                case ']' -> { if (st.isEmpty() || st.pop() != '[') return false; }
                case '}' -> { if (st.isEmpty() || st.pop() != '{') return false; }
                default -> { }
            }
        }
        return st.isEmpty();
    }
}
