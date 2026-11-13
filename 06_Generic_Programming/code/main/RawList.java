import java.util.ArrayList;

/** Approach 1: a list of Object: no type checking, mandatory casts, run-time errors. */
public class RawList {
    private final ArrayList<Object> myList = new ArrayList<>();
    public void add(Object o) { myList.add(o); }
    public Object get(int i) { return myList.get(i); }

    public static void main(String[] args) {
        RawList generic = new RawList();
        generic.add("hello");
        generic.add(10);
        generic.add(10.23f);
        String ok = (String) generic.get(0);                 // OK
        System.out.println(ok);
        if (generic.get(1) instanceof String) System.out.println("a string");
        else System.out.println("element 1 is not a String: " + generic.get(1).getClass().getSimpleName());
        try { String bad = (String) generic.get(1); }       // compiles, fails at RUN time
        catch (ClassCastException e) { System.out.println("ClassCastException at run time"); }
    }
}
