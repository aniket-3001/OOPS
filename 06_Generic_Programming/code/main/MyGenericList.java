import java.util.ArrayList;

/** A generic class: T is a type parameter supplied by the client. */
public class MyGenericList<T> {
    private final ArrayList<T> myList = new ArrayList<>();
    public void add(T o) { myList.add(o); }
    public T get(int i) { return myList.get(i); }       // no cast needed by the client
    public int size() { return myList.size(); }
}
