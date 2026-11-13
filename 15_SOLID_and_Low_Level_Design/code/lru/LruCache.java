import java.util.*;

/** LRU cache with O(1) get and put: a HashMap for lookup plus a doubly linked list for recency order. */
public class LruCache<K, V> {
    private static final class Node<K, V> {
        final K key; V value; Node<K, V> prev, next;
        Node(K key, V value) { this.key = key; this.value = value; }
    }

    private final int capacity;
    private final Map<K, Node<K, V>> map = new HashMap<>();
    private final Node<K, V> head = new Node<>(null, null);   // sentinel: most recent after head
    private final Node<K, V> tail = new Node<>(null, null);   // sentinel: least recent before tail

    public LruCache(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be positive");
        this.capacity = capacity;
        head.next = tail; tail.prev = head;
    }

    public Optional<V> get(K key) {
        Node<K, V> n = map.get(key);
        if (n == null) return Optional.empty();
        unlink(n); addFirst(n);                                 // mark as most recently used
        return Optional.of(n.value);
    }

    public void put(K key, V value) {
        Node<K, V> n = map.get(key);
        if (n != null) { n.value = value; unlink(n); addFirst(n); return; }
        if (map.size() == capacity) {                            // evict the least recently used
            Node<K, V> lru = tail.prev;
            unlink(lru); map.remove(lru.key);
        }
        n = new Node<>(key, value);
        map.put(key, n); addFirst(n);
    }

    public int size() { return map.size(); }

    private void unlink(Node<K, V> n) { n.prev.next = n.next; n.next.prev = n.prev; }
    private void addFirst(Node<K, V> n) { n.next = head.next; n.prev = head; head.next.prev = n; head.next = n; }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<K, V> n = head.next; n != tail; n = n.next) { sb.append(n.key).append('=').append(n.value); if (n.next != tail) sb.append(", "); }
        return sb.append("]").toString();
    }

    /** The one-line JDK alternative: LinkedHashMap in access order. */
    static <K, V> Map<K, V> viaLinkedHashMap(int capacity) {
        return new LinkedHashMap<>(16, 0.75f, true) {
            @Override protected boolean removeEldestEntry(Map.Entry<K, V> eldest) { return size() > capacity; }
        };
    }

    public static void main(String[] args) {
        LruCache<Integer, String> c = new LruCache<>(2);
        c.put(1, "one"); c.put(2, "two");
        System.out.println(c.get(1) + " " + c);          // 1 becomes most recent
        c.put(3, "three");                                // evicts 2
        System.out.println(c.get(2) + " " + c);
        c.put(1, "uno");                                  // update moves to front
        c.put(4, "four");                                 // evicts 3
        System.out.println(c + " size " + c.size());

        Map<Integer, String> m = viaLinkedHashMap(2);
        m.put(1, "one"); m.put(2, "two"); m.get(1); m.put(3, "three");
        System.out.println(m);
        try { new LruCache<>(0); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
