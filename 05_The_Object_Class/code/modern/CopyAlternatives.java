import java.util.ArrayList;
import java.util.List;

/** Modern ways to "copy" an object without Cloneable. */
public class CopyAlternatives {

    // 1. A record is immutable: no copy needed, and a "wither" returns a modified copy.
    record Point(int x, int y) {
        Point withX(int newX) { return new Point(newX, y); }
    }

    // 2. A mutable class with a mutable field: copy constructor makes the deep copy explicit.
    static class Team {
        private final String name;
        private final List<String> members;

        Team(String name, List<String> members) {
            this.name = name;
            this.members = new ArrayList<>(members);       // defensive copy on the way in
        }
        Team(Team other) {                                 // copy constructor
            this(other.name, other.members);               // copies the list again
        }
        void add(String m) { members.add(m); }
        List<String> getMembers() { return List.copyOf(members); }   // immutable snapshot on the way out
        @Override public String toString() { return name + members; }
    }

    // 3. Static factory that documents what it copies.
    static Team copyOf(Team t) { return new Team(t); }

    public static void main(String[] args) {
        Point p = new Point(1, 2);
        Point q = p.withX(10);
        System.out.println(p + " " + q + " equal? " + p.equals(new Point(1, 2)));

        Team a = new Team("A", List.of("ann", "bob"));
        Team b = new Team(a);              // copy constructor
        Team c = copyOf(a);                // static factory
        a.add("cat");
        System.out.println(a + " " + b + " " + c);

        List<String> snapshot = a.getMembers();
        try { snapshot.add("x"); } catch (UnsupportedOperationException e) { System.out.println("snapshot is read-only"); }
    }
}
